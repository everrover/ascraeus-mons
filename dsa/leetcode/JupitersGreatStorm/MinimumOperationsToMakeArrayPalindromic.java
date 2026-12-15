package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/minimum-operations-to-make-array-palindromic/
 *
 * Union-find over values: the answer is (distinct values) - (connected components).
 * - Each mirrored pair (nums[i], nums[n-1-i]) forces its two values to end up equal. An operation
 *   rewrites every occurrence of a value, so values that are equal stay equal: we merge whole values,
 *   never single positions.
 * - Treat each distinct value as a vertex and each mirrored pair as an edge. Every vertex in a component
 *   must end up as one value. A component with k values needs at least k-1 operations, because each
 *   operation removes at most one distinct value from it. k-1 also suffices: fold the values into one
 *   representative along a spanning tree.
 * - So the answer is the number of spanning-tree edges, which is the number of unions that succeed.
 *   A pair whose values already share a root costs nothing, which is how a repeated pair such as (6,26)
 *   and (26,6) is counted once.
 * - Values go up to 10^9, so they are first mapped to dense ids with a HashMap, then a DSU with path
 *   halving runs on those ids.
 *
 * TC: O(n log n) worst case, near O(n) in practice (path halving) SC: O(n)
 * #array #hash-table #two-pointers #union-find #graph #medium
 */

class MinimumOperationsToMakeArrayPalindromic {
  private int[] parent;
  private int find(int x) {
    while (parent[x] != x) {
      parent[x] = parent[parent[x]];
      x = parent[x];
    }
    return x;
  }
  public int minOperations(int[] nums) {
    Map<Integer, Integer> id = new HashMap<>();
    for (int num : nums) id.putIfAbsent(num, id.size());
    parent = new int[id.size()];
    for (int i = 0; i < parent.length; i++) parent[i] = i;
    int ops = 0;
    for (int i = 0, j = nums.length - 1; i < j; i++, j--) {
      int a = find(id.get(nums[i])), b = find(id.get(nums[j]));
      if (a != b) {
        parent[a] = b;
        ops++;
      }
    }
    return ops;
  }
}

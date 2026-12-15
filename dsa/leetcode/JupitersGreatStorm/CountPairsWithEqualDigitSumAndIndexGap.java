package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/count-pairs-with-equal-digit-sum-and-index-gap/
 *
 * Group by digit sum, then a two-pointer count inside each group.
 * - Only pairs with the same digit sum can be valid, so bucket the indices by digit sum. Indices are
 *   appended in increasing order, so every bucket list is already sorted, with no sort needed.
 * - Within a bucket L, for each left position idx, the valid partners are exactly the suffix of L whose
 *   values are >= L[idx] + d. Let jdx be the first such position; then idx contributes |L| - jdx pairs.
 * - L[idx] + d only grows as idx grows, so jdx never moves back. It sweeps each bucket once, which makes
 *   the counting linear in the bucket's size. Since d >= 1, jdx is always past idx, so no pair (i, i) or
 *   reversed pair is counted.
 * - Pair counts reach about n^2 / 2 ≈ 5 * 10^9, so the answer is accumulated in a long.
 * - Cost: digit sums are O(n · D); the bucket sweeps add only O(n) in total.
 *
 * TC: O(n · D), D = digits per value (<= 10) SC: O(n)
 * #array #hash-table #math #two-pointers #counting #medium
 */

class CountPairsWithEqualDigitSumAndIndexGap {
  public long countPairs(int[] nums, int d) {
    Map<Integer, List<Integer>> summap = new HashMap<>();
    long res = 0;
    for(int i=0; i<nums.length; i++){
      int sum = 0, tmp = nums[i];
      while(tmp>0){
        sum += tmp%10;
        tmp/=10;
      }
      summap.putIfAbsent(sum, new ArrayList<>());
      summap.get(sum).add(i);
    }
    for(Map.Entry<Integer,List<Integer>> e: summap.entrySet()){
      List<Integer> list = e.getValue();
      int jdx = 0;
      for(int idx=0; idx<list.size(); idx++){
        while(jdx<list.size()) if(list.get(jdx) - list.get(idx) >= d) break; else jdx++;
        res += list.size()-jdx;
      }
    }
    return res; 
  }
}

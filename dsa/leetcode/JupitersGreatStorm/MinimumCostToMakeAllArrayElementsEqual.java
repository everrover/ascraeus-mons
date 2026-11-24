package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/minimum-cost-to-make-all-array-elements-equal/
 *
 * Greedy over maximal equal-value blocks.
 * - Fix the final value v. Positions never overwritten form one contiguous run of original v's; everything else must be covered by
 *   one prefix op (pivot = leftmost cell of the run) and one suffix op (pivot = rightmost cell of the run). Pivoting at the run's
 *   edges is optimal since any interior pivot re-pays for cells already equal to v.
 * - For a maximal block [i, j-1] of value v the cost is (i + (n - j)) * v = (n - len) * v. A pivot must satisfy 0 < idx < n-1, so
 *   only blocks containing an interior index are eligible (the scan starts at i = 1 and stops before n-1).
 * - If the block touches index 0 (nums[0] == nums[1], i == 1) only the suffix op is needed: cost (n - j) * v; symmetrically, if it
 *   touches n-1 only the prefix op is needed: cost i * v. A block spanning the whole array costs 0.
 * - Answer = min over all eligible blocks; products are taken in long to avoid overflow (n * v up to 1e14).
 *
 * TC: O(n) SC: O(1)
 * #array #greedy #medium
 */

class MinimumCostToMakeAllArrayElementsEqual {
  public long minCost(int[] nums) {
    final int N = nums.length;
    long res = Long.MAX_VALUE;
    int i=1, cnt;
    while(i<N-1){
      int j=i;
      while(j<N && nums[j] == nums[i]) j++;
      if(i <= 1 && nums[1] == nums[0]){
        cnt = N-j; // (N-1)-(j-1)
        res = Math.min(res, (long)cnt*(long)nums[i]);
      }
      if(j >= N-1 && nums[i] == nums[N-1]){
        cnt = i;
        res = Math.min(res, (long)cnt*(long)nums[i]);
      }
      cnt = N-j+i;
      res = Math.min(res, (long)cnt*(long)nums[i]);
      i=j;
    }
    return res;
  }
}

// l l l l l l l m m m m r r r r r
// 0             7    10 11      15
//               i       j
// 7*m + (n-10-1=5)*m
// i*m + ((n-1)-(j-1))*m = (n-(j-i)-2)*m
// 12*m

// l l l l l l l l l m r r r r r r
//                   i j
// (n-3)*m
// l m r
// 3-3*m

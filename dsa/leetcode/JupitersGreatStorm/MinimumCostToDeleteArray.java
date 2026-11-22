package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/minimum-cost-to-delete-array/
 *
 * Each element is either paid for (it is an endpoint of some deleted subarray) or free (it is strictly inside one), so the task is to choose which elements to pay for.
 * - nums[0] and nums[n-1] can never be strictly inside a subarray, so they are always paid.
 * - Every operation has exactly two paid endpoints, so the total number of paid elements is even. Any even-sized set containing both ends is achievable by pairing the paid elements up and deleting the free ones inside the pairs. So the only constraint is parity: the number of paid interior elements must be even.
 * - Greedy: pay every negative interior element, since each one lowers the cost. If their count is even, that is optimal.
 * - If the count is odd, parity must be fixed by exactly one change, picking the cheaper of:
 *   - unpaying the negative closest to zero (cost -smneg, where smneg is the largest negative), or
 *   - paying the smallest non-negative interior element (cost smpos).
 *   The code adds smpos when smneg + smpos < 0, otherwise subtracts smneg. When there is no non-negative interior element, smpos stays at MAX and the second option is chosen.
 * - n = 2 has no interior, so the answer is just nums[0] + nums[1]. Sums are accumulated in long.
 *
 * TC: O(n) SC: O(1)
 * #array #greedy #hard
 */

class MinimumCostToDeleteArray {
  public long minCost(int[] nums) {
    if(nums.length <= 1) return 0L;
    long res = nums[0]+nums[nums.length-1];
    int negcnt = 0, smneg = Integer.MIN_VALUE, smpos = Integer.MAX_VALUE;
    for(int i=1; i<nums.length-1; i++){
      if(nums[i] < 0) {
        res += nums[i];
        negcnt++;
        smneg = Math.max(smneg, nums[i]);
      }else{
        smpos = Math.min(smpos, nums[i]);
      }
    }
    if(negcnt%2 == 1){
      if(smneg + smpos < 0) res += smpos;
      else res -= smneg;
    }
    return res;
  }
}

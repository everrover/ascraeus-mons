package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/count-dominant-elements/
 *
 * Single pass, comparing each element with the average of its existing neighbours.
 * - An end element has exactly one neighbour, so its "average" is just that neighbour: it is dominant iff nums[0] >= nums[1] (or nums[n-1] >= nums[n-2]). A lone element has no neighbours and is dominant by definition.
 * - For an interior i, nums[i] >= (a+b)/2 is checked in integers: since nums[i] is an integer, nums[i] >= avg is equivalent to nums[i] >= ceil(avg). This avoids a floating-point comparison (a+b is at most 200, so the double division is exact anyway).
 * - Count every index that satisfies its condition.
 *
 * TC: O(n) SC: O(1)
 * #array #simulation #easy
 */

class CountDominantElements {
  public int countDominantElements(int[] nums) {
    if(nums.length == 1) return 1;
    int res = 0;
    if(nums.length > 1 && nums[0] >= nums[1]) res++;
    for(int i=1; i<nums.length-1; i++) if(nums[i] >= (int)Math.ceil((double)(nums[i-1]+nums[i+1])/2)) res++;
    if(nums.length > 1 && nums[nums.length-1] >= nums[nums.length-2]) res++;
    return res;
  }
}

package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * Salesforce OA - Q1 (no public link, same idea as LeetCode 532. K-diff Pairs in an Array)
 *
 * Question:
 * A number of bids are received for a project. Determine the number of distinct pairs of project costs
 * where their absolute difference is some target value. Two pairs are distinct if they differ in at least
 * one value.
 * Eg. n = 3, projectCosts = [1,3,5], target = 2 -> Output = 2 (pairs [1,3] and [3,5])
 * Eg. n = 5, projectCosts = [1,5,3,4,2], target = 2 -> Output = 3
 *
 * Approach:
 * Count the distinct pairs of project costs whose absolute difference equals target. Two pairs are
 * distinct if they differ in at least one value, so pairs are counted by value, not by index.
 * - Count every cost in a frequency map. Then each distinct cost x only has to look "upwards": the pair
 * (x, x + target) exists exactly when x + target is also in the map. Looking only upwards means a pair is
 * never counted twice, and duplicates of the same cost collapse into one key.
 * - target == 0 is the special case, x + 0 is x itself, so x pairs with a second copy of itself. It counts
 * only when its frequency is at least 2.
 * - A negative target is the same as its absolute value, since the difference is absolute.
 * - Keys are longs so that x + target can't overflow int.
 * - Example: [1,5,3,4,2], target 2 -> (1,3), (3,5), (2,4) = 3.
 *
 * TC: O(n) SC: O(n)
 * #array #hash-table #counting #easy
 */

class DistinctProjectCostPairsWithTargetDifference {
  public int countPairs(int[] projectCosts, int target) {
    long diff = Math.abs((long) target);
    Map<Long, Integer> freq = new HashMap<>();
    for (int cost : projectCosts) freq.merge((long) cost, 1, Integer::sum);
    int pairs = 0;
    for (Map.Entry<Long, Integer> e : freq.entrySet()) {
      if (diff == 0) {
        if (e.getValue() >= 2) pairs++; // needs a second copy of the same cost
      } else if (freq.containsKey(e.getKey() + diff)) {
        pairs++; // only look upwards so each pair is counted once
      }
    }
    return pairs;
  }
}

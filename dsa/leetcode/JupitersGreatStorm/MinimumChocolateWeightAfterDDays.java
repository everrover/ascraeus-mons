package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * Salesforce OA - Q2 (no public link)
 *
 * Question:
 * You have n chocolates with weights given in an array weights[n], where weights[i] represents the weight
 * of the ith chocolate. Each day, you can pick one chocolate, consume half of its weight (calculated as
 * floor(weights[i]/2)) and keep the remaining portion. Calculate the minimum possible total weight of the
 * chocolates after d days. Note that you can eat from the same chocolate multiple times.
 * Eg. weights = [2,3], d = 1 -> Output = 4
 *
 * Approach:
 * Each day, pick one chocolate, eat floor(w/2) of it and keep the rest, i.e. w becomes w - floor(w/2) = ceil(w/2).
 * After d days, minimise the total weight left. The same chocolate can be picked many times.
 * - A day spent on weight w removes floor(w/2) from the total, and that amount never decreases as w grows.
 * So the best move on any day is the largest chocolate. Greedy works because eating a chocolate only
 * shrinks it, it can never make some other chocolate more valuable to eat later.
 * - A MaxHeap (PriorityQueue in reverse order) hands out the current largest in O(log n). Pop it, push
 * back ceil(w/2), and subtract the eaten part from the running total.
 * - Early exit: once the largest is 1, floor(1/2) = 0, so nothing can be removed any more. Without this a
 * huge d would loop for ages. Each chocolate halves at most ~log2(w) times before it hits 1, so the loop runs
 * at most n*log(maxW) times no matter how big d is.
 * - Total is kept as a long, the sum of many weights can overflow int.
 * - Example: [2,3], d=1 -> eat from 3 (eat 1, keep 2) -> [2,2] -> 4.
 *
 * TC: O(n + min(d, n log W) * log n) SC: O(n)
 * #array #greedy #heap #priority-queue #medium
 */

class MinimumChocolateWeightAfterDDays {
  public long minTotalWeight(int[] weights, int d) {
    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    long total = 0;
    for (int w : weights) {
      maxHeap.offer(w);
      total += w;
    }
    while (d-- > 0 && !maxHeap.isEmpty()) {
      int largest = maxHeap.poll();
      int eaten = largest / 2; // floor(w/2)
      if (eaten == 0) break; // largest is <= 1, nothing left to eat anywhere
      total -= eaten;
      maxHeap.offer(largest - eaten); // the kept portion, ceil(w/2)
    }
    return total;
  }
}

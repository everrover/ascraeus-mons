package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/game-of-divisible-sums/
 *
 * Score-difference DP over suffixes. The total of the remaining elements is fixed, so maximizing your own score is the same as maximizing your lead (own score minus opponent's).
 * - Let W(i) be the best lead the player about to move can get from the suffix starting at i, with W(n) = 0.
 * - A move takes one or two leftmost elements for s points and leaves suffix j (i+1 or i+2). If s % 3 == 0 the turn passes, so the opponent's best lead from j is W(j) and the gain is s - W(j). Otherwise the same player moves again and the gain is s + W(j). W(i) is the max over the legal moves.
 * - The code stores this in dp[i][turn], where the second index is a sign flag rather than a real player: dp[i][1] = -dp[i][0]. Passing recurses with turn = 1, which negates the child's value, and keeping the move recurses with turn = 0. That gives s - W(j) and s + W(j) respectively, so dp[i][0] is exactly W(i).
 * - The answer is W(0), Alice's score minus Bob's. Sums go up to about 10^14, hence long.
 *
 * TC: O(n) SC: O(n)
 * #array #dynamic-programming #game-theory #medium
 */

class GameOfDivisibleSums {
  public Long maxDifference(int[] nums) {
    Long [][]dp = new Long[nums.length][2];
    // for(int []d: dp) {d[0] = d[1] = -1;}
    return dfs(nums, 0, 0, dp);
  }
  private long dfs(int []nums, int i, int turn, Long [][]dp){
    if(i>=nums.length) return 0;
    if(dp[i][turn] != null) return dp[i][turn];
    long picked1 = Long.MIN_VALUE, picked2 = Long.MIN_VALUE;

    picked1 = nums[i];
    if(picked1 % 3 == 0) picked1+=dfs(nums, i+1, 1, dp);
    else picked1+=dfs(nums, i+1, 0, dp);

    if(i+1<nums.length) { // pick 2
        picked2 = nums[i] + nums[i+1];
        if(picked2 % 3 == 0) picked2+=dfs(nums, i+2, 1, dp);
        else picked2+=dfs(nums, i+2, 0, dp);
    }
    long res = Math.max(picked1, picked2)*(turn==0?1L:(-1L));
    return dp[i][turn] = res;
  }
}

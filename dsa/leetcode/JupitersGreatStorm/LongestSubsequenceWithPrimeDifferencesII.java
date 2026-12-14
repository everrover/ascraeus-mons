package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/longest-subsequence-with-prime-differences-ii/
 *
 * Longest-path DP over a DAG of indices, with a sieve for O(1)-ish primality checks.
 * - Draw an edge i -> j for every i < j with |nums[j] - nums[i]| prime. A good subsequence is exactly
 *   a path in this graph, and edges only go forward, so it is acyclic and longest paths are
 *   well-defined. dp[i] = longest good subsequence starting at i:
 *   dp[i] = 1 + max(dp[j]) over edges i -> j (1 if there are none). Answer: max over i of dp[i].
 * - Every difference is below 10^7, so one Sieve of Eratosthenes up to 10^7 answers every primality
 *   query. The set is static and built only on the first call, so its cost is paid once across all
 *   test cases rather than per call.
 * - memo[i] = 0 doubles as "not computed", which is safe because every real dp value is >= 1.
 * - Recursion depth is at most n = 1000, so the top-down DFS cannot overflow the stack.
 *
 * TC: O(M log log M + n²), M = 10^7 (sieve, built once) SC: O(M + n)
 * #array #math #dynamic-programming #number-theory #sieve #medium
 */

class LongestSubsequenceWithPrimeDifferencesII {
  private static Set<Integer> primes = new HashSet<>();
  private static void genPrimes(int n, Set<Integer> primes) {
    if (n < 2) return;

    boolean[] isPrime = new boolean[n + 1];
    Arrays.fill(isPrime, true);
    isPrime[0] = false;
    isPrime[1] = false;

    for (int p = 2; p * p <= n; p++) {
      if (isPrime[p]) for (int i = p * p; i <= n; i += p) isPrime[i] = false;
    }
    for (int i = 2; i <= n; i++) if (isPrime[i]) primes.add(i);
  }
  private static int dfs(int []nums, int idx, int []memo){
    if(idx >= nums.length) return 0;
    if(memo[idx] != 0) return memo[idx];
    int res = 1;
    for(int i=idx+1; i<nums.length; i++){
      if(primes.contains(Math.abs(nums[i]-nums[idx]))) {
        res = Math.max(res, 1+dfs(nums, i, memo));
      }
    }
    return memo[idx] = res;
  }
  public int longestGoodSubsequence(int[] nums) {
    if(primes.isEmpty()){
      genPrimes((int)1e7, primes);
    }
    int res = 0;
    int []memo = new int[nums.length];
    for(int i=0; i<nums.length; i++) res = Math.max(res, dfs(nums, i, memo));
    return res;
  }
}

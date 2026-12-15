package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/longest-subsequence-with-prime-differences-i/
 *
 * Value-independent closed form: the answer depends only on n = nums.length.
 * - Adjacent picked indices must differ by a prime, and the smallest prime is 2. So no two picks can be
 *   consecutive, and a good subsequence of length k spans at least 2(k-1) + 1 index positions:
 *   2(k-1) + 1 <= n  =>  k <= ceil(n/2).
 * - The bound is reached by taking every other index 0, 2, 4, ...: every gap is exactly 2, which is
 *   prime, giving ceil(n/2) elements. Hence the answer is ceil(n/2), whatever the values are.
 * - The commented-out path is the general approach (the one that carries over to part II): sieve the
 *   primes up to 100, then memoised DFS with dp[i] = 1 + max(dp[i + p]) over primes p with i + p < n.
 *   It is O(n * pi(n)) and returns the same result; the closed form makes it unnecessary here.
 *
 * TC: O(1) SC: O(1)
 * #array #math #number-theory #easy
 */

class LongestSubsequenceWithPrimeDifferencesI {private static List<Integer> primes = new LinkedList<>();
  private static void genPrimes(int n, List<Integer> primes) {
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
    for(int diff: primes){
      if(idx+diff>=nums.length) break;
      res = Math.max(res, 1+dfs(nums, idx+diff, memo));
    }
    return memo[idx] = res;
  }
  public int longestGoodSubsequence(int[] nums) {
    return (int)Math.ceil(nums.length/2.0);
    // if(primes.isEmpty()){
    //   genPrimes((int)1e2, primes);
    // }
    // int res = 0;
    // int []memo = new int[nums.length];
    // for(int i=0; i<nums.length; i++) res = Math.max(res, dfs(nums, i, memo));
    // return res;
  }
}

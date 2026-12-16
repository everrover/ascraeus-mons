package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/smallest-balanced-split-queries/
 *
 * First/last occurrence per letter, a monotone balance, and a precomputed table of all 351 queries.
 * - Restricted to letters in [c..d], a letter x counts on the left of split i iff first[x] <= i, and on
 *   the right iff last[x] > i. So both distinct counts come straight from the two arrays.
 * - balance(i) = left(i) - right(i) is non-decreasing in i: moving the split right can only add letters
 *   to the left and remove them from the right. The splits where left == right therefore form one
 *   contiguous run, and the smallest one is the first i with balance(i) >= 0, found by binary search.
 *   If balance is > 0 there, the run is empty: the balance jumped over 0, so return -1.
 * - Letters outside [c..d], and letters absent from s, contribute nothing. When no letter in range
 *   appears, balance(0) = 0, giving split 0 (the "yz" cases).
 * - A query depends only on its pair (c, d), and there are only 26*27/2 = 351 pairs. Each is answered
 *   once, in O(26 log n), into memo[c][d], so every query is an O(1) lookup.
 * 
 * Followup: can we find all valid splits for a query?
 * Ans: Yes, the contiguous run of valid splits is [lo..hi], where lo is the first i with balance(i) >= 0
 *  and hi is the last i with balance(i) <= 0. Both can be found by binary search.
 *
 * TC: O(n + 351 · 26 · log n + q) SC: O(1) extra (26x26 table) + O(q) output
 * #array #string #hash-table #binary-search #prefix-sum #hard
 */

class SmallestBalancedSplitQueries {
  // balance(i) = (#letters in [c..d] seen in s[0..i]) - (#letters in [c..d] seen in s[i+1..n-1])
  private int balance(int[] first, int[] last, int c, int d, int i) {
    int bal = 0;
    for (int x = c; x <= d; x++) {
      if (first[x] == -1) continue;
      if (first[x] <= i) bal++;
      if (last[x] > i) bal--;
    }
    return bal;
  }
  private int smallestSplit(int[] first, int[] last, int c, int d, int n) {
    int lo = 0, hi = n - 2, res = -1;
    while (lo <= hi) {
      int mid = (lo + hi) >>> 1;
      if (balance(first, last, c, d, mid) >= 0) {
        res = mid;
        hi = mid - 1;
      } else lo = mid + 1;
    }
    return res != -1 && balance(first, last, c, d, res) == 0 ? res : -1;
  }
  public int[] balancedSplits(String s, String[] queries) {
    int n = s.length();
    int[] first = new int[26], last = new int[26];
    Arrays.fill(first, -1);
    for (int i = 0; i < n; i++) {
      int c = s.charAt(i) - 'a';
      if (first[c] == -1) first[c] = i;
      last[c] = i;
    }
    int[][] memo = new int[26][26];
    for (int c = 0; c < 26; c++)
      for (int d = c; d < 26; d++) memo[c][d] = smallestSplit(first, last, c, d, n);
    int[] ans = new int[queries.length];
    for (int j = 0; j < queries.length; j++)
      ans[j] = memo[queries[j].charAt(0) - 'a'][queries[j].charAt(1) - 'a'];
    return ans;
  }
}

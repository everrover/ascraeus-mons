package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * Salesforce Interview - Round 2, Q1 (no public link)
 *
 * Question:
 * You are given a string S that represents a compressed format, where each character is followed by an
 * integer indicating its frequency. The string may be improperly compressed -- the same character may
 * appear multiple times with separate values.
 * Produce a properly compressed string such that:
 * - each char appears exactly once
 * - characters are in alphabetical order
 * - the freq of each character is the sum of all its frequencies in the original string
 * Return the resulting compressed string.
 * Eg. S = "a3c9b2c1" -> "a3b2c10"
 * ('c' appears twice with frequencies 9 and 1, so combine them into 10, then order the letters alphabetically)
 * Eg. S = "a12b56c1" -> "a12b56c1" (counts can have more than one digit)
 * Constraints:
 * 1 <= size(S) <= 100000
 * all characters in S are lowercase english 'a'-'z'
 * 1 <= freq of each character in S <= 1000
 *
 * Approach:
 * There are only 26 possible letters, so a plain long[26] indexed by ch - 'a' does the job, no map needed.
 * - Walk the string. Read one letter, then read digits until the next letter, building the number as
 * num = num * 10 + digit. The count is not a single digit, so reading one char after the letter is wrong.
 * - Add the number to freq[ch - 'a']. Repeated letters just keep adding up.
 * - Output the letters from 'a' to 'z', skipping the ones with a zero count. Walking the array in index
 * order is the alphabetical sort, so there is no sorting step.
 * - Interview notes: my first attempt with a map and putIfAbsent threw a heap exception on the big input,
 * and it only cleared the 1st of the 2 hidden tests. The fix was the array with int x = ch - 'a'.
 * Do remember the second case, a12b56c1, which has multi-digit counts.
 *
 * TC: O(n) SC: O(1), the 26 slot array (plus the output string)
 * #string #hash-table #counting #easy
 */

class BetterCompression {
  public static String betterCompression(String s) {
    long[] freq = new long[26];
    int i = 0, n = s.length();

    while (i < n) {
      char ch = s.charAt(i++);
      long num = 0;
      while (i < n && Character.isDigit(s.charAt(i))) {
        num = num * 10 + (
          s.charAt(i++) - '0'
        );
      }
      freq[ch - 'a'] += num;
    }

    StringBuilder sb = new StringBuilder();
    for (int c = 0; c < 26; c++) {
      if (freq[c] > 0) sb.append((char) ('a' + c)).append(freq[c]);
    }
    return sb.toString();
  }
}

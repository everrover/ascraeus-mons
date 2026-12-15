package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/find-the-mirror-exception/
 *
 * Hash-set membership over distinct values.
 * - Being a Mirror Exception is a property of a value, not of a position, so de-duplicate nums into a
 *   set first. That gives O(1) lookups and checks each distinct value once.
 * - For each value v, build rev(v) by repeatedly taking the last digit: n = n*10 + tmp%10. Leading zeros
 *   of the reversal (trailing zeros of v) vanish on their own, because n stays 0 until the first non-zero
 *   digit. So the trailing-zero strip before the loop is harmless but not needed: 10 -> 01 -> 1 either way.
 * - v is the exception iff rev(v) is not in the set. Since at most one distinct value qualifies, the first
 *   hit is the answer; if none qualifies, return -1. Palindromes such as 7 or 11 map to themselves and
 *   never qualify.
 *
 * TC: O(n · d), d = digits per value (<= 3) SC: O(n)
 * #array #hash-table #math #easy
 */

class FindTheMirrorException {
  public int findMirrorException(int[] nums) {
    Set<Integer> s = new HashSet<>();
    for(int num: nums) s.add(num);
    for(int num: s){
      int n = 0, tmp = num;
      while(tmp%10 == 0 && tmp > 0) tmp/=10;
      while(tmp > 0) {
        n = n*10+tmp%10;
        tmp/=10;
      }
      if(!s.contains(n)) return num;
    }
    return -1;
  }
}

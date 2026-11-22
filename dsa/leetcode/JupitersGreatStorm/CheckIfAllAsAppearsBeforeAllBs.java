package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
 *
 * Every 'a' precedes every 'b' exactly when the first 'b' sits after the last 'a'.
 * - One pass records lasta (index of the last 'a', -1 if none) and firstb (index of the first 'b', 101 if none, above the max length of 100).
 * - If there is no 'a', lasta = -1 so any firstb passes; if there is no 'b', firstb = 101 exceeds any lasta. Both cases correctly return true.
 * - Equivalently, the string must contain no "ba" substring, i.e. it is sorted.
 *
 * TC: O(n) SC: O(1)
 * #string #easy
 */

class CheckIfAllAsAppearsBeforeAllBs {
  public boolean checkString(String s) {
    int firstb = 101, lasta = -1;
    for(int i=0; i<s.length(); i++){
      if(s.charAt(i) == 'a') lasta = i;
      if(s.charAt(i) == 'b' && firstb == 101) firstb = i;
    }
    return firstb > lasta;
  }
}

package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/minimum-range-after-sum-operations/
 *
 * Sort the triple so x <= y <= z. Two candidate outcomes matter:
 * - Do nothing: range = z - x.
 * - Replace z with x + y (only useful when x + y <= z): the triple becomes {x, y, x+y}, whose range is (x+y) - x = y.
 *
 * Did a small simulation for the reason below. The only time the replacement is useful is when x + y <= z. 
 * Within one operation, or never.
 * 
 * Why nothing better exists: all values are positive, so any operation replaces some element with a sum strictly larger than each
 * of the other two. Hence the middle value of the sorted triple never decreases, and after at least one operation the new element
 * is the maximum, so range = (new max) - (min of the two untouched) >= the larger untouched value >= y. Thus the answer is
 * min(z - x, y), which the code realises by applying the replacement only when x + y <= z (i.e. y <= z - x) and re-sorting.
 *
 * TC: O(1) SC: O(1)
 * #math #sorting #medium
 */

class MinimumRangeAfterSumOperations {
  public int minRange(int a, int b, int c) {
    int []ele = new int[]{a,b,c};
    Arrays.sort(ele);
    if(ele[0]+ele[1] <= ele[2]){
      // ele[2] = ele[1]+ele[0];
      // Arrays.sort(ele);
      return ele[1];
    }
    return ele[2]-ele[0];
  }
  // sm(a,b), 
}
/**
a,b,c
b-c|a-c|a-b

b+c,b,c               a,a+c,c              a,b,a+b
c|b-c|b               a|c|a-c              a|b|a-b

b+c,2b+c,c  b+c,b,2b+c  a+2c,a+c,c  a,a+c,2a+c  a+2b,b,a+b  a,2a+b,a+b
b|2b|c|2c|a|2a

2b+2c,2b+c,c b+2c,2b+c,c 3b+c,b,2b+c b+c,3b+2c,2b+c
c,b,b+c,2b+c,b
 */

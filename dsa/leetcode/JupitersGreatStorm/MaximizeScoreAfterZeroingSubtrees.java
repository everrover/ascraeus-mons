package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * https://leetcode.com/problems/maximize-score-after-zeroing-subtrees/
 *
 * Post-order tree DP. Let dp[u] be the best total the subtree of u can contribute, given that no
 * ancestor zeroes it. Zeroing a child's subtree wipes everything inside it, so whatever choices were
 * made below that child no longer matter; otherwise the child's subtree is untouched by u and
 * contributes its own best, dp[v]. The subtrees are therefore independent, and the order in which
 * nodes are processed is irrelevant.
 * - Leaf: dp[u] = score[u].
 * - Non-leaf: start from score[u] + sum of dp[v] over the children. Zeroing child v changes this by
 *   exactly -dp[v], so the best child to zero is the one with the smallest dp[v].
 *   - op[u] = 1 (must zero one): subtract min dp[v], even if it is positive.
 *   - op[u] = 0 (may zero one): subtract min dp[v] only if it is negative, i.e. min(0, min dp[v]).
 * - The answer is dp[0]. |dp| <= n * 10^4 = 10^9, so int does not overflow.
 * - The visited array and its commented-out checks are unused: every node has exactly one parent,
 *   so the DFS from the root reaches each node once.
 *
 * TC: O(n) SC: O(n)
 * #tree #depth-first-search #dynamic-programming #medium
 */

class MaximizeScoreAfterZeroingSubtrees {
  public int maxScore(int[] parent, int[] ops, int[] score) {
    int N = parent.length;

    List<Integer> []adj = new List[N];
    for(int i=0; i<N; i++) adj[i] = new ArrayList<>();
    for(int i=1; i<N; i++) adj[parent[i]].add(i);
    int []sum = new int[N];
    boolean []v = new boolean[N];

    dfsprepsum(0, adj, score, ops, v, sum);
    return sum[0];
  }
  private int dfsprepsum(int curr, final List<Integer> []adj, final int []score, final int []ops, boolean []v, final int []sum){
    // if(curr >= adj.length) return 0; // - since it's a tree
    // if(v[curr]) return sum[curr]; 
    // v[curr] = true;
    int tsum = score[curr], minsum = Integer.MAX_VALUE;
    for(int i: adj[curr]) {
      int tmpsum = dfsprepsum(i, adj, score, ops, v, sum);
      tsum += tmpsum;
      minsum = Math.min(minsum, tmpsum);
    }
    // no child
    if(adj[curr].isEmpty()) return sum[curr]= tsum;

    return sum[curr] = tsum - (ops[curr]==1?minsum:Math.min(0,minsum));
  }
}

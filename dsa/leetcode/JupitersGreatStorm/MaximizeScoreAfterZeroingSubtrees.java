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
 * 
 * HAD WE BEEN ALLOWED TO ZERO ANY OF THE SUBTREEs, THE PROBLEM WOULD HAVE BEEN TRIVIAL still: for 
 * op=1, we would attempt to zero either the -ve values at leaves or the smallest positive value at
 *  a non-leaf node. For op=0, we would zero only the -ve values at leaves.
 * 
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

  /**
   * Follow-up: each non-leaf may zero the subtree of ANY proper descendant, not just a child. Still
   * at most one pick per node (exactly one when op = 1).
   *
   * The children are no longer independent. The kept nodes K form a connected set containing the
   * root (nothing can zero the root). Call a node that is zeroed but whose parent is kept a cut
   * point. Every cut point must be picked by a kept ancestor, and since each node picks only one
   * subtree, different cut points need different ancestors. E.g. root -> a -> {-5, -5, -5}: only
   * two picks exist (root and a), so at most two of the -5s can go, and here zeroing a outright
   * (total 1) beats that. Two nodes may pick the same cut point, so an op = 1 node in K is
   * satisfied by any cut point below it at no cost. An op = 1 node inside a zeroed subtree is
   * free, since whatever it picks is already zero.
   *
   * dp[u][k][b] = best total of u's subtree with u kept, where k = cut points below u still
   * waiting for a pick from u's ancestors (k <= depth(u)), b = whether u's subtree has any cut point.
   * - Merge child v: zero it (+0, k+1, b=1), or keep it in any state (+dp[v][j][bv], k+j, b|bv).
   * - Then u spends its own pick on a waiting cut point: k = max(0, k-1). A non-leaf with op = 1
   *   and b = 0 has nothing legal to pick, so that state is dropped.
   * - Answer: best dp[0][0][b]; the root has no ancestors left to cover anything.
   * Bottom-up assignment is exact: an ancestor's pick can serve every cut point a deeper node's
   * pick can, so using the deepest available pick first never hurts (Hall's condition on a chain).
   *
   * Example 1 becomes 19 instead of 16. Checked against brute force over all pick combinations.
   * TC: O(n^2) worst case (tree knapsack, k capped by depth and subtree size) SC: O(n^2)
   */
  private static final long NEG = Long.MIN_VALUE / 4;

  public long maxScoreAnyDescendant(int[] parent, int[] ops, int[] score) {
    int N = parent.length;
    List<Integer> []adj = new List[N];
    for(int i=0; i<N; i++) adj[i] = new ArrayList<>();
    for(int i=1; i<N; i++) adj[parent[i]].add(i);
    long [][]root = dfsAnyDescendant(0, 0, adj, ops, score);
    return Math.max(root[0][0], root[0][1]);
  }

  private long[][] dfsAnyDescendant(int u, int depth, final List<Integer> []adj, final int []ops, final int []score){
    long [][]cur = {{score[u], NEG}};
    for(int v: adj[u]) {
      long [][]dv = dfsAnyDescendant(v, depth+1, adj, ops, score);
      // before u's own pick, at most depth+1 cut points can still be covered
      int cap = Math.min(depth+1, cur.length-1 + Math.max(1, dv.length-1));
      long [][]nxt = new long[cap+1][2];
      for(long []row: nxt) Arrays.fill(row, NEG);
      for(int k=0; k<cur.length; k++) for(int b=0; b<2; b++) {
        if(cur[k][b] == NEG) continue;
        if(k+1 <= cap) nxt[k+1][1] = Math.max(nxt[k+1][1], cur[k][b]); // zero v
        for(int j=0; j<dv.length && k+j<=cap; j++) for(int bv=0; bv<2; bv++) { // keep v
          if(dv[j][bv] == NEG) continue;
          nxt[k+j][b|bv] = Math.max(nxt[k+j][b|bv], cur[k][b] + dv[j][bv]);
        }
      }
      cur = nxt;
    }
    if(adj[u].isEmpty()) return cur;

    long [][]res = new long[Math.min(depth, cur.length-1) + 1][2];
    for(long []row: res) Arrays.fill(row, NEG);
    for(int k=0; k<cur.length; k++) for(int b=0; b<2; b++) {
      if(cur[k][b] == NEG || (ops[u] == 1 && b == 0)) continue;
      int nk = Math.max(0, k-1); // u's own pick
      if(nk < res.length) res[nk][b] = Math.max(res[nk][b], cur[k][b]);
    }
    return res;
  }
}

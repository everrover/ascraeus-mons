package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * Salesforce Interview - Round 1, Q2 (no public link, follow-up of Q1, LeetCode 124. Binary Tree Maximum Path Sum)
 *
 * Question:
 * Print the path of the maximum path sum.
 * (Same setup as Q1: binary tree, a path is any connected sequence of nodes, values can be negative.)
 *
 * Approach:
 * Same DFS as Q1, but also remember where the best path is, then rebuild it.
 * - While computing gain(node) (best downward path starting at node), store it per node. Also remember the
 * peak, the node whose two-sided sum node.val + max(0, gainL) + max(0, gainR) is the best seen.
 * - Rebuild from the peak. Walk down the left side: at each node follow the child with the larger gain, as
 * long as that gain is positive. Same for the right side. The left walk is reversed, so the path reads
 * left end -> peak -> right end.
 * - The stored gains are what make the walk O(h): no need to search again at each step.
 * - If two paths tie on the sum, any one of them is a valid answer, this returns the first found.
 * - An empty tree prints an empty path.
 *
 * TC: O(n) SC: O(n) for the gain map (O(h) extra for the stack)
 * #tree #binary-tree #dfs #backtracking #hard
 */

class PrintPathOfMaximumPathSum {
  static class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  private int best;
  private TreeNode peak;
  private Map<TreeNode, Integer> gain;

  /** Prints the path values and returns them, in path order. */
  public List<Integer> printMaxPath(TreeNode root) {
    List<Integer> vals = new ArrayList<>();
    for (TreeNode n : maxPathNodes(root)) vals.add(n.val);
    System.out.println(vals);
    return vals;
  }

  List<TreeNode> maxPathNodes(TreeNode root) {
    List<TreeNode> path = new ArrayList<>();
    if (root == null) return path;
    best = Integer.MIN_VALUE;
    peak = null;
    gain = new IdentityHashMap<>();
    dfs(root);

    List<TreeNode> left = new ArrayList<>();
    for (TreeNode n = positive(peak.left); n != null; n = nextDown(n)) left.add(n);
    Collections.reverse(left); // deepest on the left side comes first
    path.addAll(left);
    path.add(peak);
    for (TreeNode n = positive(peak.right); n != null; n = nextDown(n)) path.add(n);
    return path;
  }

  private int dfs(TreeNode node) {
    if (node == null) return 0;
    int l = Math.max(0, dfs(node.left));
    int r = Math.max(0, dfs(node.right));
    if (node.val + l + r > best) { // strictly better, so the first best path wins on ties
      best = node.val + l + r;
      peak = node;
    }
    int g = node.val + Math.max(l, r);
    gain.put(node, g);
    return g;
  }

  // a child is only worth walking into if its gain is positive
  private TreeNode positive(TreeNode child) {
    return child != null && gain.get(child) > 0 ? child : null;
  }

  // the child that the best downward path from node continues into, or null if it stops at node
  private TreeNode nextDown(TreeNode node) {
    TreeNode l = positive(node.left), r = positive(node.right);
    if (l == null) return r;
    if (r == null) return l;
    return gain.get(l) >= gain.get(r) ? l : r;
  }
}

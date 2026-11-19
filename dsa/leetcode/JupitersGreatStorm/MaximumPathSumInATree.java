package dsa.leetcode.JupitersGreatStorm;

import java.util.*;

/**
 * Salesforce Interview - Round 1, Q1 (no public link, same as LeetCode 124. Binary Tree Maximum Path Sum)
 *
 * Question:
 * Maximum path sum in a tree.
 * (Taken as a binary tree: a path is any sequence of connected nodes, with no node repeated. It does not
 * have to start at or pass through the root, and node values can be negative.)
 *
 * Approach:
 * Every path has a single topmost node, the "peak". So try every node as the peak and keep the best.
 * - gain(node) = the best sum of a path that starts at node and only goes downwards.
 * gain(node) = node.val + max(0, gain(left), gain(right)). A negative branch is dropped (clipped to 0),
 * it can only make the path worse.
 * - A path peaking at node can use both branches: node.val + max(0, gain(left)) + max(0, gain(right)).
 * That is a candidate for the answer, but it can't be returned to the parent, since a parent can only extend
 * a single branch. So the DFS returns the one-sided gain and updates the answer with the two-sided sum.
 * - The answer starts at Integer.MIN_VALUE, so an all-negative tree gives its largest single node, not 0.
 * - An empty tree returns 0.
 *
 * TC: O(n) SC: O(h), h = height of the tree (recursion stack)
 * #tree #binary-tree #dfs #hard
 */

class MaximumPathSumInATree {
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

  public int maxPathSum(TreeNode root) {
    if (root == null) return 0;
    best = Integer.MIN_VALUE;
    gain(root);
    return best;
  }

  // best sum of a downward path starting at node
  private int gain(TreeNode node) {
    if (node == null) return 0;
    int l = Math.max(0, gain(node.left));
    int r = Math.max(0, gain(node.right));
    best = Math.max(best, node.val + l + r); // path peaking at this node, uses both branches
    return node.val + Math.max(l, r); // parent can only extend one branch
  }
}

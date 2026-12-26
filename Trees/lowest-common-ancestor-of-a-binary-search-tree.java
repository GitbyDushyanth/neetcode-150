/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // Base case: reached leaf's child or found one of the target nodes
        if (root == null || root == p || root == q) {
            return root;
        }
        
        // Search left and right subtrees
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        
        // If both subtrees return a node, current root is the LCA
        if (left != null && right != null) {
            return root;
        }
        
        // Otherwise, return whichever subtree found a target (or null if neither did)
        return (left != null) ? left : right;
    }
}

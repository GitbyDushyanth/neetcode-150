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
    Map<Integer, Integer> map = new HashMap<>();
    int preInd = 0;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = preorder.length;
        for (int i = 0; i < n; i++) {
            map.put(inorder[i], i);
        }
        return solve(preorder, 0, n - 1);
    }

    public TreeNode solve(int[] preorder, int left, int right) {
        if (right < left)
            return null;

        int rootVal = preorder[preInd++];
        TreeNode root = new TreeNode(rootVal);

        int mid = map.get(rootVal);
        root.left = solve(preorder, left, mid - 1);
        root.right = solve(preorder, mid + 1, right);

        return root;
    }
}

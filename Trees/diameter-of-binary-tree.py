# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        maxDia = 0
        def height(root: Optional[TreeNode]) -> int:
            nonlocal maxDia
            if root is None:
                return -1
            left = height(root.left)
            right = height(root.right)

            maxDia = max(maxDia, left + right + 2)

            return max(left, right) + 1
        
        height(root)
        return maxDia

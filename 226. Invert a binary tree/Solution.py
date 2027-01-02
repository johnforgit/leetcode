# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def invertTree(self, root: TreeNode | None) -> TreeNode | None:
        if not root:
            return None

        originalLeft = root.left
        root.left = root.right
        root.right = originalLeft
        
        # invert the left and subtrees recursively
        self.invertTree(root.left)
        self.invertTree(root.right)
        return root
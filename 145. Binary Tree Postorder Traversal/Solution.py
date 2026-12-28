# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:

    def postorder(self, root: TreeNode, ans: list[int]):
        if root:
            self.postorder(root.left, ans)
            self.postorder(root.right, ans)
            ans.append(root.val)

    def postorderTraversal(self, root: TreeNode | None) -> list[int]:
        if not root:
            return []
        ans = []
        self.postorder(root, ans)
        return ans

    
    
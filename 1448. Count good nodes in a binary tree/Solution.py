# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def goodNodes(self, root: TreeNode) -> int:
        # at the beginning assume the root is the max value
        
        # perform preorder dfs
        def dfs(node, maxVal):
            if not node:
                return 0

            # if the current node's value is greater than the maxVal
            # set found or res = 1
            res = 1 if node.val >= maxVal else 0

            # update the max value also
            maxVal = max(maxVal, node.val)
        
            # perform dfs recursively for left and right subtrees
            res += dfs(node.left, maxVal)
            res += dfs(node.right, maxVal)

            return res
        
        return dfs(root, root.val)
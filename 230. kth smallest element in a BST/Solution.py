# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def kthSmallest(self, root: TreeNode | None, k: int) -> int:
        

        '''
        There are two approaches to this problem
        1. Read all values of the tree into a list and sort it
            Return list[k-1]
            As the list is sorted, it's guaranteed to give the kth smallest
            element
        2. The tree is already sorted. So we travel to the leftmost leaf node
            and traverse backwards from there. We return the kth node we
            encounter while traversing from the leftmost leaf node
        '''
        
        '''
        1st method
        values = []
        waiting = [root]
        while waiting:
            # pop() take the last item of the list
            node = waiting.pop()
            # None means a missing child
            if node is None:
                continue
            values.append(node.val)
            waiting.append(node.right)
            waiting.append(node.left)
           values.sort()
           return values[k-1]
        '''

        # 2nd method
        path = []
        node = root
        while True:
            # None marks a missing child
            while node:
                path.append(node)
                node = node.left
            # take the most recent node off the path
            node = path.pop()
            k -= 1
            if k==0:
                return node.val
            node = node.right
            
            
            
            
# runtime - 0ms
# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def kthSmallest(self, root: TreeNode | None, k: int) -> int:
        # inorder traversal of bst gives sorted array

        self.res = None
        self.k = 0
        self.earlyinorder(root, k)
        return self.res
    
    def earlyinorder(self, root, k):
        if not root or self.res is not None:
            return

        self.earlyinorder(root.left, k)
        self.k+=1
        if self.k==k:
            self.res = root.val
            return
        self.earlyinorder(root.right, k)



        
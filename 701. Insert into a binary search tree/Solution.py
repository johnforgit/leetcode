class Solution:
    def insertIntoBST(self, root: TreeNode | None, target: int) -> TreeNode | None:
        newNode = TreeNode(target)
        if root is None:
            return newNode

        curr = root
        while curr is not None:
            if target < curr.val:
                if curr.left is not None:
                    curr = curr.left
                else:
                    curr.left = newNode
                    break
            else:
                if curr.right is not None:
                    curr = curr.right
                else:
                    curr.right = newNode
                    break


        return root
		
		
		
# runtime - 0ms -- recursive solution

class Solution:
    def insertIntoBST(self, root: TreeNode | None, val: int) -> TreeNode | None:
        if root is None:
            return  TreeNode(val)
        if val < root.val:
            root.left=self.insertIntoBST(root.left,val)
        else:
            root.right=self.insertIntoBST(root.right,val)
        return root        

        

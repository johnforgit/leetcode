class Solution 
{
    public TreeNode insertIntoBST(TreeNode root, int target) 
	{
        TreeNode newNode = new TreeNode(target);
        if(root == null) return newNode;
        
        TreeNode curr = root;
        while(curr != null) {
            if(curr.val > target) {
                if(curr.left != null) {
                    curr = curr.left;
                } else {
                    curr.left = newNode;
                    break;
                }
            } else {
                if(curr.right != null) {
                    curr = curr.right;
                } else {
                    curr.right = newNode;
                    break;
                }
            }
        }
        return root;
    }
}
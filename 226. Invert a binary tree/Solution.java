
class Solution {
    public TreeNode invertTree(TreeNode root) {
        if(root == null)
            return null;

        TreeNode originalLeft = root.left;
        root.left = root.right;
        root.right = originalLeft;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
}


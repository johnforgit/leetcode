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
    public int goodNodes(TreeNode root) {
        // assume the max value is the one of root's
        return dfs(root, root.val);
    }

    public int dfs(TreeNode node, int max_val) {
        int res;
        if(node == null)
            return 0;
        if(node.val >= max_val)
            res = 1;
        else 
            res = 0;
        max_val = Math.max(max_val, node.val);
        
        // perform dfs on the left and right subtrees of the current node
        res += dfs(node.left, max_val);
        res += dfs(node.right, max_val);

        return res;
    }
}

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
    public int goodNodes(TreeNode root) {
        return countGoodNodes(root,Integer.MIN_VALUE);
    }

    public int countGoodNodes(TreeNode node, int maxSoFar) {
        if(node == null)
            return 0;
        int count = 0;
        if(node.val >= maxSoFar) {
            count = 1;
            maxSoFar = node.val;
        }

        count += countGoodNodes(node.left, maxSoFar);
        count += countGoodNodes(node.right, maxSoFar);
        return count;
    }
}


// runtime - 1ms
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
    private void dfs(TreeNode root,int[] ans,int max){
        if(root.val>=max){
            ans[0]++;
            max=root.val;
        }
        if(root.left!=null)
            dfs( root.left, ans, max);
        if(root.right!=null)
            dfs( root.right, ans, max);
    }
    public int goodNodes(TreeNode root) {
        int[] ans=new int[1];
         dfs( root, ans, root.val);
         return ans[0];
    }
}
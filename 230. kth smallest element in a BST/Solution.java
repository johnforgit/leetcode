import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> path = new ArrayDeque<>();
        TreeNode node = root;

        while (true) {
            while (node != null) {
                path.push(node);
                node = node.left;
            }

            node = path.pop();
            k--;
            if (k == 0) {
                return node.val;
            }

            node = node.right;
        }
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
class Solution 
{
    
	int count = 0;
	int result = Integer.MIN_VALUE;

	public int kthSmallest(TreeNode root, int k) 
	{
		traverse(root, k);
		return result;
	}

	public void traverse(TreeNode root, int k) 
	{
		if(root == null) return;
		traverse(root.left, k);
		count ++;
		if(count == k) result = root.val;
		traverse(root.right, k);       
	}
}
#include <stack>

class Solution {
public:
    int kthSmallest(TreeNode* root, int k) {
        std::stack<TreeNode*> path;
        TreeNode* node = root;

        while (true) {
            while (node != nullptr) {
                path.push(node);
                node = node->left;
            }

            node = path.top();
            path.pop();
            --k;
            if (k == 0) {
                return node->val;
            }

            node = node->right;
        }
    }
};


/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:

    int inorder(TreeNode* root, int k, int &count){
        if(root==NULL) return -1;
        int left = inorder(root->left, k, count);
        if(left != -1) return left;
        count++;
        if(count == k) return root->val;
        return inorder(root->right, k, count);
    }

    int kthSmallest(TreeNode* root, int k) {
        int count = 0;
        return inorder(root,k,count);
    }
};
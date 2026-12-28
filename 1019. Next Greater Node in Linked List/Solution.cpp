/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */
class Solution {
public:
    vector<int> nextLargerNodes(ListNode* head) {
        vector<int> values;
        while (head != nullptr) {
            values.push_back(head->val);
            head = head->next;
        }

        vector<int> ans(values.size(), 0);
        stack<int> stack;
        const int n = static_cast<int>(values.size());

        for (int i = 0; i < n; ++i) {
            int value = values[i];

            while (!stack.empty() && values[stack.top()] < value) {
                int smaller = stack.top();
                stack.pop();
                ans[smaller] = value;
            }

            stack.push(i);
        }

        return ans;
    }
};
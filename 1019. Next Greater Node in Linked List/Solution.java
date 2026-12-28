/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nextLargerNodes(ListNode head) {
        List<Integer> values = new ArrayList<>();
        while (head != null) {
            values.add(head.val);
            head = head.next;
        }

        int[] ans = new int[values.size()];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < values.size(); i++) {
            int value = values.get(i);

            while (!stack.isEmpty() && values.get(stack.peek()) < value) {
                int smaller = stack.pop();
                ans[smaller] = value;
            }

            stack.push(i);
        }

        return ans;
    }
}
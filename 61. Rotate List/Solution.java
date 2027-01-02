class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null || k == 0) {
            return head;
        }

        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k %= length;
        if (k == 0) {
            return head;
        }

        ListNode newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }

        ListNode newHead = newTail.next;
        newTail.next = null;
        tail.next = head;

        return newHead;
    }
}



// runtime - 0ms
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
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }

        // 1. Get the exact length of the LinkedList
        ListNode fast = head;
        int length = 0;
        while (fast != null) {
            fast = fast.next;
            length++;
        }

        // 2. Reduce k and exit early if no rotation is needed
        int r = k % length;
        if (r == 0) {
            return head;
        }

        // 3. Move (length - r) steps from dummy to reach the new tail
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode slow = dummy;
        for (int j = 0; j < length - r; j++) {
            slow = slow.next;
        }

        // 4. Split the list and attach the second half in front of head (no reversal)
        ListNode second = slow.next;
        slow.next = null;

        ListNode temp = second;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head;

        return second;
    }
}
/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/

class Solution {
    public Node flatten(Node head) {
        Node curr = head;

        while(curr != null) {
            // if there is a child pointer 
            if(curr.child != null) {
                Node next = curr.next;
                Node tail = curr.child;
                // go till the very end of that level
                while(tail.next != null) {
                    tail = tail.next;
                }
                // next pointer will point to the child and
                // the child's prev will point to curr
                // remove the child node as we flattened it
                curr.next = curr.child;
                curr.child.prev = curr;
                curr.child = null;

                // the tail should point to the actual next node of curr
                // and the prev of next node should point to the tail
                tail.next = next;
                if(next != null)
                    next.prev = tail;
            }
            curr = curr.next;
        }
        return head;
    }
}
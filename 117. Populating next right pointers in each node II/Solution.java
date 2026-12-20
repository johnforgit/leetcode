/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root == null)
            return root;
        Node curr=root;
        Node nextDummyHead = new Node(0);
        Node p = nextDummyHead;
        while(curr != null) {
            // iterate at the current level
            if(curr.left != null) {
                p.next = curr.left;
                p=p.next;
            }
            if(curr.right != null) {
                p.next = curr.right;
                p = p.next;
            }

            // move to the next level
            if(curr.next != null) {
                curr = curr.next;
            } 
            else {
                curr = nextDummyHead.next;
                nextDummyHead.next = null;
                p = nextDummyHead;
            }
        }
        return root;
    }
}


// using BFS traversal

// class Solution {
//     public Node connect(Node root) {
//         if (root == null) return root;

//         Queue<Node> q = new LinkedList<>();
//         q.add(root);

//         while (!q.isEmpty()) {
//             int level = q.size();
//             while (level-- > 0) {
//                 Node curr = q.poll();
//                 if (level != 0) curr.next = q.peek();
//                 if (curr.left != null) q.add(curr.left);
//                 if (curr.right != null) q.add(curr.right);
//             }
//         }

//         return root;
//     }
// }


// runtime - 0ms

// class Solution {
//     public Node connect(Node root) {

//         if (root == null) {
//             return null;
//         }

//         Node current = root;

//         while (current != null) {

//             Node dummy = new Node(0);
//             Node tail = dummy;

//             while (current != null) {

//                 if (current.left != null) {
//                     tail.next = current.left;
//                     tail = tail.next;
//                 }

//                 if (current.right != null) {
//                     tail.next = current.right;
//                     tail = tail.next;
//                 }

//                 current = current.next;
//             }

//             current = dummy.next;
//         }

//         return root;
//     }
// }
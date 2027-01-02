class Solution:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if head is None or head.next is None or k == 0:
            return head

        length = 1
        tail = head
        while tail.next is not None:
            tail = tail.next
            length += 1

        k %= length
        if k == 0:
            return head

        new_tail = head
        for _ in range(length - k - 1):
            new_tail = new_tail.next

        new_head = new_tail.next
        new_tail.next = None
        tail.next = head

        return new_head
		
		
		
# runtime - 0ms
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def rotateRight(self, head: ListNode | None, k: int) -> ListNode | None:
        if head is None:
            return None
        size = 0
        ptr = head
        while ptr is not None:
            size += 1
            ptr = ptr.next
        # number of rotations can be larger that length of list
        k %= size
        if k == 0: 
            return head
        ptr1, ptr2 = head, head
        for _ in range(k):
            ptr1 = ptr1.next
        while ptr1.next is not None:
            ptr1 = ptr1.next
            ptr2 = ptr2.next
        ptr1.next = head
        new_head = ptr2.next
        ptr2.next = None
        return new_head

class Solution(object):
    def detectCycle(self, head):
        slow = fast = head
        while fast and fast.next:
            slow, fast = slow.next, fast.next.next
            if slow == fast: break
        else: return None  # if not (fast and fast.next): return None
        while head != slow:
            head, slow = head.next, slow.next
        return head


# runtime - 40ms
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None

class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:

        slow = head 
        fast = head 

        while fast is not None and fast.next is not None:
            slow = slow.next 
            fast = fast.next.next

            if slow == fast: 
                slow = head 

                while slow != fast:
                    slow = slow.next 
                    fast = fast.next 

                return slow 

        return None


# runtime - 41ms
class Solution:

    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        slow = head
        fast = head

        # Phase 1: Find the collision point inside the cycle
        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

            # collision point
            if slow == fast:
                # Phase 2: Reset slow to head and advance both 1 step at a time
                slow = head
                while slow != fast:
                    slow = slow.next
                    fast = fast.next
                return slow

        return None


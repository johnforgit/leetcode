# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def nextLargerNodes(self, head: Optional[ListNode]) -> List[int]:
        '''
        # using monotonic stack

        values = []
        while head:
            values.append(head.val)
            head = head.next
        
        ans = [0]*len(values)
        stack = []
        for i, value in enumerate(values):
            while stack and values[stack[-1]] < value:
                smaller = stack.pop()
                ans[smaller] = value
            stack.append(i)
        
        return ans
        '''
        ans = []
        curr = head
        while curr:
            temp = curr.next
            while temp and temp.val <= curr.val:
                temp = temp.next
            if temp:
                ans.append(temp.val)
            else:
                ans.append(0)
            
            # move curr to next element
            curr = curr.next

        return ans

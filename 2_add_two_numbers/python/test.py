from typing import Optional

class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next  


class Solution:
    def addTwoNumbers(self, l1: Optional[ListNode], l2: Optional[ListNode]) -> Optional[ListNode]:
        carry = 0
        dummy = ListNode(0)
        current = dummy

        while l1 or l2 or carry:
            val1 = l1.val if l1 else 0
            val2 = l2.val if l2 else 0
            
            sum = val1 + val2 + carry
            carry = sum // 10
            current.next = ListNode(sum % 10)
            current = current.next
            
            if l1: l1 = l1.next
            if l2: l2 = l2.next

        return dummy.next

create_list = lambda arr: ListNode(arr[0], create_list(arr[1:])) if arr else None        
def print_list(node):
    if node:
        print(node.val)
        print_list(node.next)
    else:
        None

l1 = create_list([9, 9, 9, 9, 9, 9, 9])
l2 = create_list([9,9,9,9])

solution = Solution()
result = solution.addTwoNumbers(l1, l2)
print_list(result)

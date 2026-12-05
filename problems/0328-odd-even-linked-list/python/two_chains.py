class Solution:
    def oddEvenList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head:
            return None
        odd = head  # tail of the chain of nodes at positions 1, 3, 5, ...
        even_head = even = head.next  # the chain of nodes at positions 2, 4, 6, ...
        while even and even.next:
            odd.next = even.next  # the node after an even one is odd
            odd = odd.next
            even.next = odd.next  # the node after that is even (or None)
            even = even.next
        odd.next = even_head  # the even chain follows the odd chain
        return head

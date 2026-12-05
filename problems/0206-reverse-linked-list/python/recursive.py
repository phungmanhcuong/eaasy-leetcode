class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head  # nothing or one node: already reversed
        new_head = self.reverseList(head.next)  # the rest, reversed; head.next is now its LAST node
        head.next.next = head  # hang the old head behind it
        head.next = None
        return new_head

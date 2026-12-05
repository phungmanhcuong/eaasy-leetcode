class Solution:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        prev = None  # the part already reversed
        cur = head  # the part still to do
        while cur:
            # the right-hand side is evaluated first, so cur.next is read before it is overwritten
            cur.next, prev, cur = prev, cur, cur.next
        return prev

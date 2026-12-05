class Solution:
    def reverseBetween(self, head: Optional[ListNode], left: int, right: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        before = dummy
        for _ in range(left - 1):
            before = before.next
        first = before.next  # first node of the stretch
        prev, cur = None, first
        for _ in range(right - left + 1):  # the standard reversal, for right - left + 1 nodes
            cur.next, prev, cur = prev, cur, cur.next
        before.next = prev  # prev is the new first node of the stretch
        first.next = cur  # cur is the node after the stretch
        return dummy.next

class Solution:
    def reverseBetween(self, head: Optional[ListNode], left: int, right: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        before = dummy  # the node in front of the stretch
        for _ in range(left - 1):
            before = before.next
        tail = before.next  # first node of the stretch; it ends up as its last
        for _ in range(right - left):
            move = tail.next  # take the node after the tail ...
            tail.next = move.next
            move.next = before.next  # ... and put it at the front of the stretch
            before.next = move
        return dummy.next

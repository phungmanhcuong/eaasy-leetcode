class Solution:
    def partition(self, head: Optional[ListNode], x: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        boundary = dummy  # last node of the "small" part
        while boundary.next and boundary.next.val < x:
            boundary = boundary.next  # the leading small nodes are already in place
        prev = boundary
        while prev.next:
            cur = prev.next
            if cur.val < x:
                prev.next = cur.next  # unlink cur
                cur.next = boundary.next  # and insert it right after the boundary
                boundary.next = cur
                boundary = cur
            else:
                prev = cur
        return dummy.next

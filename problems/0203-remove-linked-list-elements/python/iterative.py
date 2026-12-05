class Solution:
    def removeElements(self, head: Optional[ListNode], val: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)  # the head may be removed: give it a predecessor
        prev = dummy
        while prev.next:
            if prev.next.val == val:
                prev.next = prev.next.next  # unlink; stay: the new successor must be checked too
            else:
                prev = prev.next
        return dummy.next

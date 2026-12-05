class Solution:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        prev = dummy  # the last node known to stay
        cur = head
        while cur:
            if cur.next and cur.next.val == cur.val:
                value = cur.val
                while cur and cur.val == value:
                    cur = cur.next  # skip the whole run
                prev.next = cur  # cut the run out; prev does not move: cur may start another run
            else:
                prev = cur  # a value that occurs once: it stays
                cur = cur.next
        return dummy.next

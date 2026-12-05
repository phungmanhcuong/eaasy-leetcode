class Solution:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        group_prev = dummy  # the node in front of the group
        while True:
            kth = group_prev
            for _ in range(k):
                kth = kth.next
                if not kth:
                    return dummy.next  # fewer than k nodes left: they stay as they are
            group_next = kth.next
            # reverse the group; starting with prev = group_next links the new tail to the rest at once
            prev, cur = group_next, group_prev.next
            while cur is not group_next:
                cur.next, prev, cur = prev, cur, cur.next
            new_tail = group_prev.next  # the old first node is now the last of the group
            group_prev.next = kth  # the old k-th node is now the first
            group_prev = new_tail

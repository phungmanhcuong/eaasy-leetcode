class Solution:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        cur = head
        while cur and cur.next:
            if cur.next.val == cur.val:
                cur.next = cur.next.next  # bypass the copy; stay: the new successor may be a copy too
            else:
                cur = cur.next
        return head

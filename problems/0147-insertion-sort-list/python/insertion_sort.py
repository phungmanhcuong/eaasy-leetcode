class Solution:
    def insertionSortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode(0, head)  # in front of the sorted part
        tail = head  # last node of the sorted part
        while tail and tail.next:
            cur = tail.next  # the next node to insert
            if cur.val >= tail.val:
                tail = cur  # already in place: the sorted part just grows
                continue
            tail.next = cur.next  # unlink cur
            prev = dummy
            while prev.next.val <= cur.val:  # find the last node not larger than cur (stable)
                prev = prev.next
            cur.next = prev.next  # insert cur after prev
            prev.next = cur
        return dummy.next

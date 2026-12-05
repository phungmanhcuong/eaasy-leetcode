class Solution:
    def mergeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = tail = ListNode(0)
        total = 0
        cur = head.next  # skip the first 0
        while cur:
            if cur.val == 0:
                tail.next = ListNode(total)  # one node per stretch between zeros
                tail = tail.next
                total = 0
            else:
                total += cur.val
            cur = cur.next
        return dummy.next

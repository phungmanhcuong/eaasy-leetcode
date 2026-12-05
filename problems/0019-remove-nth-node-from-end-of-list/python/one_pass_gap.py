class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        dummy = ListNode(0, head)  # so that removing the head is not a special case
        fast = slow = dummy
        for _ in range(n):
            fast = fast.next  # fast is now n nodes ahead of slow
        while fast.next:  # move both until fast is the last node
            fast = fast.next
            slow = slow.next
        slow.next = slow.next.next  # slow is the node before the one to remove
        return dummy.next

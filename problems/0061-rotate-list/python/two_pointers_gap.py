class Solution:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if not head:
            return None
        n = 0
        node = head
        while node:
            n += 1
            node = node.next
        k %= n
        if k == 0:
            return head
        fast = head
        for _ in range(k):
            fast = fast.next  # fast is k nodes ahead
        slow = head
        while fast.next:  # when fast is the last node, slow is the new tail
            fast = fast.next
            slow = slow.next
        new_head = slow.next
        slow.next = None
        fast.next = head  # the old tail continues with the old head
        return new_head

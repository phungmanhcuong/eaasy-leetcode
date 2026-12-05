class Solution:
    def splitListToParts(self, head: Optional[ListNode], k: int) -> List[Optional[ListNode]]:
        n = 0
        node = head
        while node:
            n += 1
            node = node.next
        base, extra = divmod(n, k)
        parts = []
        node = head
        for i in range(k):
            dummy = tail = ListNode(0)
            for _ in range(base + (1 if i < extra else 0)):
                tail.next = ListNode(node.val)  # the input list is left untouched
                tail = tail.next
                node = node.next
            parts.append(dummy.next)
        return parts

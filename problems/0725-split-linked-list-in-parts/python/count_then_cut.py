class Solution:
    def splitListToParts(self, head: Optional[ListNode], k: int) -> List[Optional[ListNode]]:
        n = 0
        node = head
        while node:
            n += 1
            node = node.next
        base, extra = divmod(n, k)  # every part has `base` nodes; the first `extra` parts have one more
        parts = [None] * k
        node = head
        for i in range(k):
            if not node:
                break
            parts[i] = node
            for _ in range(base + (1 if i < extra else 0) - 1):
                node = node.next  # walk to the last node of this part
            node.next, node = None, node.next  # cut, and continue with the rest
        return parts

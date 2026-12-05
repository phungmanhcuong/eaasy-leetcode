class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        seen = set()
        node = head
        while node:
            if node in seen:
                return node  # the first node met a second time is where the cycle begins
            seen.add(node)
            node = node.next
        return None

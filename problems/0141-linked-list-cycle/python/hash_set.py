class Solution:
    def hasCycle(self, head: Optional[ListNode]) -> bool:
        seen = set()  # nodes are hashed by identity, not by value
        node = head
        while node:
            if node in seen:
                return True  # this node was visited before
            seen.add(node)
            node = node.next
        return False

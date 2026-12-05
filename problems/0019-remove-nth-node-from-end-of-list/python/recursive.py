class Solution:
    def removeNthFromEnd(self, head: Optional[ListNode], n: int) -> Optional[ListNode]:
        def walk(node: Optional[ListNode]) -> Tuple[Optional[ListNode], int]:
            """Returns (the list from node with the target removed, position of node counted from the end)."""
            if not node:
                return None, 0
            node.next, pos = walk(node.next)
            pos += 1
            return (node.next if pos == n else node), pos

        return walk(head)[0]

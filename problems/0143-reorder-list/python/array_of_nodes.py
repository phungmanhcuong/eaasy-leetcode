class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:
        nodes = []
        node = head
        while node:
            nodes.append(node)
            node = node.next
        lo, hi = 0, len(nodes) - 1
        while lo < hi:
            nodes[lo].next = nodes[hi]  # front -> back
            lo += 1
            if lo == hi:
                break
            nodes[hi].next = nodes[lo]  # back -> next front
            hi -= 1
        nodes[lo].next = None  # the node where the two indices met is the new tail

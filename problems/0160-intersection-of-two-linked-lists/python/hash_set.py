class Solution:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
        in_a = set()
        node = headA
        while node:
            in_a.add(node)
            node = node.next
        node = headB
        while node:
            if node in in_a:
                return node  # the first node of B that also belongs to A
            node = node.next
        return None

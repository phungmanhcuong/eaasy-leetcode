class Solution:
    def sortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        def cut(node: Optional[ListNode], width: int) -> Optional[ListNode]:
            """Cuts the list after `width` nodes and returns the head of the remainder."""
            for _ in range(width - 1):
                if not node:
                    return None
                node = node.next
            if not node:
                return None
            rest, node.next = node.next, None
            return rest

        n = 0
        node = head
        while node:
            n += 1
            node = node.next
        dummy = ListNode(0, head)
        width = 1  # runs of this length are already sorted
        while width < n:
            tail = dummy  # end of the part merged in this pass
            cur = dummy.next
            while cur:
                a = cur
                b = cut(a, width)  # b starts the second run; a's run is cut off
                cur = cut(b, width)  # the rest of the list, for the next pair
                while a and b:  # merge a and b behind tail
                    if a.val <= b.val:
                        tail.next, a = a, a.next
                    else:
                        tail.next, b = b, b.next
                    tail = tail.next
                tail.next = a or b
                while tail.next:
                    tail = tail.next
            width *= 2
        return dummy.next

class Solution:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        stack = []  # kept nodes, values never increasing
        cur = head
        while cur:
            while stack and stack[-1].val < cur.val:
                stack.pop()  # a bigger value lies to its right: remove it
            stack.append(cur)
            cur = cur.next
        for a, b in zip(stack, stack[1:]):
            a.next = b  # link the kept nodes in order
        stack[-1].next = None
        return stack[0]

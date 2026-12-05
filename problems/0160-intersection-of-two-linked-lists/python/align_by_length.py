class Solution:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
        def length(node: Optional[ListNode]) -> int:
            n = 0
            while node:
                n += 1
                node = node.next
            return n

        len_a, len_b = length(headA), length(headB)
        a, b = headA, headB
        for _ in range(len_a - len_b):
            a = a.next  # skip the surplus of the longer list
        for _ in range(len_b - len_a):
            b = b.next
        while a is not b:  # both are now equally far from the end
            a = a.next
            b = b.next
        return a

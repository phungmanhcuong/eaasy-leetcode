class Solution:
    def getIntersectionNode(self, headA: ListNode, headB: ListNode) -> Optional[ListNode]:
        a, b = headA, headB
        while a is not b:
            a = a.next if a else headB  # at the end of A, continue at the head of B
            b = b.next if b else headA  # at the end of B, continue at the head of A
        return a  # the junction, or None when both ran off the end together

class Solution:
    def swapPairs(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head  # nothing or a single node: no pair
        second = head.next
        head.next = self.swapPairs(second.next)  # the first node goes behind the swapped rest
        second.next = head
        return second

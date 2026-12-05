class Solution:
    def swapPairs(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        prev = dummy  # the node in front of the pair being swapped
        while prev.next and prev.next.next:
            first = prev.next
            second = first.next
            # prev -> first -> second -> rest   becomes   prev -> second -> first -> rest
            first.next = second.next
            second.next = first
            prev.next = second
            prev = first  # first is now the last node of the swapped pair
        return dummy.next

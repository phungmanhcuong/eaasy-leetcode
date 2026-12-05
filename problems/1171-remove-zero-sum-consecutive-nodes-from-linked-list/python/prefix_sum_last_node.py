class Solution:
    def removeZeroSumSublists(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode(0, head)
        last = {}  # prefix sum -> the last node at which it occurs
        prefix = 0
        node = dummy
        while node:
            prefix += node.val
            last[prefix] = node
            node = node.next
        prefix = 0
        node = dummy
        while node:
            prefix += node.val
            # everything up to the last node with the same prefix sum adds up to zero: jump over it
            node.next = last[prefix].next
            node = node.next
        return dummy.next

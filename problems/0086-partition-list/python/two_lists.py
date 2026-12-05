class Solution:
    def partition(self, head: Optional[ListNode], x: int) -> Optional[ListNode]:
        small_head = small = ListNode()  # dummy heads of the two parts
        large_head = large = ListNode()
        node = head
        while node:
            if node.val < x:
                small.next = node
                small = node
            else:
                large.next = node
                large = node
            node = node.next
        large.next = None  # the last node of the second part may still point into the first part
        small.next = large_head.next
        return small_head.next

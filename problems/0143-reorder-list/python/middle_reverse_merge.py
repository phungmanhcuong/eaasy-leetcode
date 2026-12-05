class Solution:
    def reorderList(self, head: Optional[ListNode]) -> None:
        # 1. the middle: slow stops at the last node of the first half
        slow = fast = head
        while fast.next and fast.next.next:
            slow = slow.next
            fast = fast.next.next
        # 2. cut, and reverse the second half
        second = None
        cur = slow.next
        slow.next = None
        while cur:
            cur.next, second, cur = second, cur, cur.next
        # 3. weave: one node of the first half, one of the reversed second half
        first = head
        while second:
            next_first, next_second = first.next, second.next
            first.next = second
            second.next = next_first
            first, second = next_first, next_second

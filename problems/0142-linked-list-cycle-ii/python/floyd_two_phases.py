class Solution:
    def detectCycle(self, head: Optional[ListNode]) -> Optional[ListNode]:
        slow = fast = head
        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next
            if slow is fast:
                # phase 2: one pointer from the head, one from the meeting point, both one step at a time
                a = head
                while a is not slow:
                    a = a.next
                    slow = slow.next
                return a  # they meet at the entrance of the cycle
        return None

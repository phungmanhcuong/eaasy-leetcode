class Solution:
    def hasCycle(self, head: Optional[ListNode]) -> bool:
        slow = fast = head
        while fast and fast.next:
            slow = slow.next  # one step
            fast = fast.next.next  # two steps
            if slow is fast:
                return True  # the fast pointer caught up from behind: both are inside a cycle
        return False  # the fast pointer reached the end

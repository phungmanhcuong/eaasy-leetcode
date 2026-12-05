class Solution:
    def swapNodes(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        front = head
        for _ in range(k - 1):
            front = front.next  # the k-th node from the start
        back, runner = head, front
        while runner.next:  # runner is k - 1 nodes ahead of back
            runner = runner.next
            back = back.next  # ends on the k-th node from the end
        front.val, back.val = back.val, front.val
        return head

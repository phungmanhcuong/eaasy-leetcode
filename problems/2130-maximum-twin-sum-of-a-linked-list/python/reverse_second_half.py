class Solution:
    def pairSum(self, head: Optional[ListNode]) -> int:
        slow = fast = head
        while fast:  # the length is even: slow stops at the start of the second half
            slow, fast = slow.next, fast.next.next
        prev = None
        while slow:  # reverse the second half
            slow.next, prev, slow = prev, slow, slow.next
        best, a, b = 0, head, prev
        while b:
            best = max(best, a.val + b.val)  # node i and its twin n - 1 - i
            a, b = a.next, b.next
        return best

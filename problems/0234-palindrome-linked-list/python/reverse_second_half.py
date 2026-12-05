class Solution:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        def reverse(node: Optional[ListNode]) -> Optional[ListNode]:
            prev = None
            while node:
                node.next, prev, node = prev, node, node.next
            return prev

        # 1. the middle: slow ends at the last node of the first half
        slow = fast = head
        while fast.next and fast.next.next:
            slow = slow.next
            fast = fast.next.next
        # 2. reverse the second half
        second = reverse(slow.next)
        # 3. compare the first half with the reversed second half
        same = True
        a, b = head, second
        while b:  # the second half is never longer than the first
            if a.val != b.val:
                same = False
                break
            a, b = a.next, b.next
        # 4. put the list back as it was
        slow.next = reverse(second)
        return same

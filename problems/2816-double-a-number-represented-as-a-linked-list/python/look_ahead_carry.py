class Solution:
    def doubleIt(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if head.val >= 5:
            head = ListNode(0, head)  # the result gets one more digit
        cur = head
        while cur:
            carry = 1 if cur.next and cur.next.val >= 5 else 0  # 5..9 doubled is 10..18
            cur.val = cur.val * 2 % 10 + carry
            cur = cur.next
        return head

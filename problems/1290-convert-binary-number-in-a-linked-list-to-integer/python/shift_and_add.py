class Solution:
    def getDecimalValue(self, head: Optional[ListNode]) -> int:
        value = 0
        while head:
            value = value * 2 + head.val  # shift left and add the new bit
            head = head.next
        return value

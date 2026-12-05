class Solution:
    def mergeInBetween(self, list1: ListNode, a: int, b: int, list2: ListNode) -> ListNode:
        before = list1  # the node just before position a
        for _ in range(a - 1):
            before = before.next
        after = before  # the node just after position b
        for _ in range(b - a + 2):
            after = after.next
        before.next = list2
        tail = list2
        while tail.next:
            tail = tail.next
        tail.next = after  # list2's end joins the rest of list1
        return list1

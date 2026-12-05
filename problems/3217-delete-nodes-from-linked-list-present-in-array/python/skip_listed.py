class Solution:
    def modifiedList(self, nums: List[int], head: Optional[ListNode]) -> Optional[ListNode]:
        remove = set(nums)
        dummy = cur = ListNode(0, head)  # so the head can be removed like any other node
        while cur.next:
            if cur.next.val in remove:
                cur.next = cur.next.next  # unlink it
            else:
                cur = cur.next
        return dummy.next

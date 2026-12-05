class Solution:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        node = head
        for _ in range(k):
            if not node:
                return head  # fewer than k nodes: leave them
            node = node.next
        # node is the first node after this group; reverse the group onto the processed rest
        prev = self.reverseKGroup(node, k)
        cur = head
        for _ in range(k):
            cur.next, prev, cur = prev, cur, cur.next
        return prev

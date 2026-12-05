class Solution:
    def sortedListToBST(self, head: Optional[ListNode]) -> Optional[TreeNode]:
        def build(start: Optional[ListNode], end: Optional[ListNode]) -> Optional[TreeNode]:
            """Builds a balanced tree from the nodes start (inclusive) up to end (exclusive)."""
            if start is end:
                return None
            slow = fast = start
            while fast is not end and fast.next is not end:  # fast moves two steps for each step of slow
                slow = slow.next
                fast = fast.next.next
            root = TreeNode(slow.val)  # slow is the middle of the range
            root.left = build(start, slow)
            root.right = build(slow.next, end)
            return root

        return build(head, None)

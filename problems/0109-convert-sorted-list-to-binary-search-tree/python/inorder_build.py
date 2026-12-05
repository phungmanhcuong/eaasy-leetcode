class Solution:
    def sortedListToBST(self, head: Optional[ListNode]) -> Optional[TreeNode]:
        n = 0
        node = head
        while node:
            n += 1
            node = node.next
        cur = head  # the next list node to turn into a tree node

        def build(size: int) -> Optional[TreeNode]:
            """Builds a balanced tree from the next `size` list nodes, consuming them in order."""
            nonlocal cur
            if size == 0:
                return None
            left = build(size // 2)  # the first half of the values: built first, as in inorder
            root = TreeNode(cur.val)  # the list has now reached this subtree's root
            cur = cur.next
            root.left = left
            root.right = build(size - size // 2 - 1)
            return root

        return build(n)

class Solution:
    def sumOfLeftLeaves(self, root: Optional[TreeNode]) -> int:
        def total(node: Optional[TreeNode], is_left: bool) -> int:
            if not node:
                return 0
            if not node.left and not node.right:
                return node.val if is_left else 0  # a leaf counts only when reached through a left link
            return total(node.left, True) + total(node.right, False)

        return total(root, False)

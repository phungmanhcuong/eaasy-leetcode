class Solution:
    def rob(self, root: Optional[TreeNode]) -> int:
        def best(node: Optional[TreeNode]) -> Tuple[int, int]:
            """Returns (best total in this subtree with the node robbed, best total with the node skipped)."""
            if not node:
                return 0, 0
            left_rob, left_skip = best(node.left)
            right_rob, right_skip = best(node.right)
            robbed = node.val + left_skip + right_skip  # the children must then be skipped
            skipped = max(left_rob, left_skip) + max(right_rob, right_skip)  # each child is free to choose
            return robbed, skipped

        return max(best(root))

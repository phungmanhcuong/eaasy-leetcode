class Solution:
    def distributeCoins(self, root: Optional[TreeNode]) -> int:
        moves = 0

        def excess(node: Optional[TreeNode]) -> int:
            """Coins minus nodes in the subtree: what must leave it (positive) or enter it (negative)."""
            nonlocal moves
            if not node:
                return 0
            left, right = excess(node.left), excess(node.right)
            moves += abs(left) + abs(right)  # each unit of imbalance crosses the edge to this node once
            return node.val + left + right - 1

        excess(root)
        return moves

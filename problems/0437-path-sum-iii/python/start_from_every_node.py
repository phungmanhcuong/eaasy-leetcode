class Solution:
    def pathSum(self, root: Optional[TreeNode], targetSum: int) -> int:
        def starting_at(node: Optional[TreeNode], remaining: int) -> int:
            """Downward paths that start exactly at this node and sum to `remaining`."""
            if not node:
                return 0
            remaining -= node.val
            return (remaining == 0) + starting_at(node.left, remaining) + starting_at(node.right, remaining)

        if not root:
            return 0
        # paths that start at the root, plus paths that lie entirely in a subtree
        return (starting_at(root, targetSum)
                + self.pathSum(root.left, targetSum)
                + self.pathSum(root.right, targetSum))

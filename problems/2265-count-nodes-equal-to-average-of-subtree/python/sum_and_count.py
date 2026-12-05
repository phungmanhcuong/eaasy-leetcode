class Solution:
    def averageOfSubtree(self, root: Optional[TreeNode]) -> int:
        matches = 0

        def walk(node) -> tuple:
            """Returns (sum, count) of the subtree."""
            nonlocal matches
            if not node:
                return 0, 0
            ls, lc = walk(node.left)
            rs, rc = walk(node.right)
            total, count = ls + rs + node.val, lc + rc + 1
            if total // count == node.val:  # the average, rounded down
                matches += 1
            return total, count

        walk(root)
        return matches

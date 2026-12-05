class Solution:
    def findBottomLeftValue(self, root: Optional[TreeNode]) -> int:
        best = [-1, 0]  # [deepest level seen, value of its first node]

        def visit(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth > best[0]:  # the first node reached at this depth is its leftmost one
                best[0], best[1] = depth, node.val
            visit(node.left, depth + 1)
            visit(node.right, depth + 1)

        visit(root, 0)
        return best[1]

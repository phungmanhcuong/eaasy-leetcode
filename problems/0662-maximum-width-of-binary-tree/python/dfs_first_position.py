class Solution:
    def widthOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        first = []  # position of the leftmost node on each depth
        best = 0

        def visit(node: Optional[TreeNode], depth: int, pos: int) -> None:
            nonlocal best
            if not node:
                return
            if depth == len(first):
                first.append(pos)  # left subtrees are visited first: this is the leftmost node of the depth
            rel = pos - first[depth]  # the same shift for every node of this depth
            best = max(best, rel + 1)
            visit(node.left, depth + 1, 2 * rel)
            visit(node.right, depth + 1, 2 * rel + 1)

        visit(root, 0, 0)
        return best

class Solution:
    def averageOfLevels(self, root: Optional[TreeNode]) -> List[float]:
        sums, counts = [], []

        def visit(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth == len(sums):  # the first node seen at this depth
                sums.append(0)
                counts.append(0)
            sums[depth] += node.val
            counts[depth] += 1
            visit(node.left, depth + 1)
            visit(node.right, depth + 1)

        visit(root, 0)
        return [s / c for s, c in zip(sums, counts)]

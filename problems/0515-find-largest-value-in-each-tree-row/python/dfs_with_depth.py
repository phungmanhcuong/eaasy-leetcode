class Solution:
    def largestValues(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        def visit(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth == len(res):
                res.append(node.val)  # the first node seen at this depth
            elif node.val > res[depth]:
                res[depth] = node.val
            visit(node.left, depth + 1)
            visit(node.right, depth + 1)

        visit(root, 0)
        return res

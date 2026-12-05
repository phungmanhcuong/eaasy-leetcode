class Solution:
    def rightSideView(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        def walk(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth == len(res):
                res.append(node.val)  # the first node reached at this depth is the rightmost one
            walk(node.right, depth + 1)  # right before left
            walk(node.left, depth + 1)

        walk(root, 0)
        return res

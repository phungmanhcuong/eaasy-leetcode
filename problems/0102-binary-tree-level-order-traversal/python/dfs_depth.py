class Solution:
    def levelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        res = []

        def walk(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth == len(res):
                res.append([])  # first node met at this depth
            res[depth].append(node.val)
            walk(node.left, depth + 1)  # left before right keeps each level in left-to-right order
            walk(node.right, depth + 1)

        walk(root, 0)
        return res

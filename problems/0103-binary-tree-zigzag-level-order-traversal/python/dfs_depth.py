class Solution:
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        levels = []

        def walk(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth == len(levels):
                levels.append([])
            levels[depth].append(node.val)
            walk(node.left, depth + 1)
            walk(node.right, depth + 1)

        walk(root, 0)
        for level in levels[1::2]:
            level.reverse()  # odd levels are read right to left; reversed in place, no copy
        return levels

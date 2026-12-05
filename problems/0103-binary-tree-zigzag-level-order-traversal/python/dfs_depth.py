class Solution:
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> List[List[int]]:
        levels = []

        def walk(node: Optional[TreeNode], depth: int) -> None:
            if not node:
                return
            if depth == len(levels):
                levels.append(deque())  # a deque: adding at the front is O(1)
            if depth % 2 == 0:
                levels[depth].append(node.val)
            else:
                levels[depth].appendleft(node.val)  # odd levels are read right to left
            walk(node.left, depth + 1)
            walk(node.right, depth + 1)

        walk(root, 0)
        return [list(level) for level in levels]

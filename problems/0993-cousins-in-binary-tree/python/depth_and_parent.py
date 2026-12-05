class Solution:
    def isCousins(self, root: Optional[TreeNode], x: int, y: int) -> bool:
        info = {}  # value -> (depth, parent value)
        stack = [(root, 0, None)]
        while stack:
            node, depth, parent = stack.pop()
            if node.val in (x, y):
                info[node.val] = (depth, parent)
            for child in (node.left, node.right):
                if child:
                    stack.append((child, depth + 1, node.val))
        (dx, px), (dy, py) = info[x], info[y]
        return dx == dy and px != py  # same depth, different parents

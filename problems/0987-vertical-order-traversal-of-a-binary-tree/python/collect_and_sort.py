class Solution:
    def verticalTraversal(self, root: Optional[TreeNode]) -> List[List[int]]:
        nodes = []  # (column, row, value)
        stack = [(root, 0, 0)]
        while stack:
            node, column, row = stack.pop()
            nodes.append((column, row, node.val))
            if node.left:
                stack.append((node.left, column - 1, row + 1))
            if node.right:
                stack.append((node.right, column + 1, row + 1))
        nodes.sort()  # by column, then row, then value
        return [[value for _, _, value in group] for _, group in groupby(nodes, key=lambda t: t[0])]

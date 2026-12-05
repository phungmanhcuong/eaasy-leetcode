class Solution:
    def getMinimumDifference(self, root: Optional[TreeNode]) -> int:
        values = []
        stack = [root]
        while stack:
            node = stack.pop()
            values.append(node.val)
            if node.left:
                stack.append(node.left)
            if node.right:
                stack.append(node.right)
        values.sort()
        return min(b - a for a, b in zip(values, values[1:]))

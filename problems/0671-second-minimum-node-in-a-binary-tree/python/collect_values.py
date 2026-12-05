class Solution:
    def findSecondMinimumValue(self, root: Optional[TreeNode]) -> int:
        values = set()
        stack = [root]
        while stack:
            node = stack.pop()
            if node:
                values.add(node.val)
                stack.append(node.left)
                stack.append(node.right)
        ordered = sorted(values)
        return ordered[1] if len(ordered) > 1 else -1

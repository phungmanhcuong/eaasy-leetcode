class Solution:
    def sumNumbers(self, root: Optional[TreeNode]) -> int:
        total = 0
        stack = [(root, root.val)]  # (node, the number formed down to it)
        while stack:
            node, number = stack.pop()
            if not node.left and not node.right:
                total += number
            if node.left:
                stack.append((node.left, number * 10 + node.left.val))
            if node.right:
                stack.append((node.right, number * 10 + node.right.val))
        return total

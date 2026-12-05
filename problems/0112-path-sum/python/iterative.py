class Solution:
    def hasPathSum(self, root: Optional[TreeNode], targetSum: int) -> bool:
        stack = [(root, targetSum - root.val)] if root else []  # (node, what is still needed below it)
        while stack:
            node, rest = stack.pop()
            if not node.left and not node.right and rest == 0:
                return True
            if node.left:
                stack.append((node.left, rest - node.left.val))
            if node.right:
                stack.append((node.right, rest - node.right.val))
        return False

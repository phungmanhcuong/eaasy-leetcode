class Solution:
    def flatten(self, root: Optional[TreeNode]) -> None:
        stack = [root] if root else []
        prev = None  # the node placed just before
        while stack:
            node = stack.pop()
            if node.right:
                stack.append(node.right)  # right is pushed first, so left is handled first
            if node.left:
                stack.append(node.left)
            if prev:
                prev.right = node
                prev.left = None
            prev = node

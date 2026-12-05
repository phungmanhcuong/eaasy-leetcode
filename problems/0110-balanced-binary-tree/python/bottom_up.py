class Solution:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        def height(node: Optional[TreeNode]) -> int:
            """The height of the subtree, or -1 when it is not balanced."""
            if not node:
                return 0
            left = height(node.left)
            if left < 0:
                return -1  # already known to be unbalanced: stop working
            right = height(node.right)
            if right < 0 or abs(left - right) > 1:
                return -1
            return 1 + max(left, right)

        return height(root) >= 0

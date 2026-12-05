class Solution:
    def findTilt(self, root: Optional[TreeNode]) -> int:
        tilt = 0

        def total(node: Optional[TreeNode]) -> int:
            """Returns the sum of the subtree and adds this node's tilt to the total."""
            nonlocal tilt
            if not node:
                return 0
            left, right = total(node.left), total(node.right)
            tilt += abs(left - right)
            return left + right + node.val

        total(root)
        return tilt

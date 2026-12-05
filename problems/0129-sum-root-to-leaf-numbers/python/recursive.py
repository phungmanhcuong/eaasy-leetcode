class Solution:
    def sumNumbers(self, root: Optional[TreeNode]) -> int:
        def total(node: Optional[TreeNode], prefix: int) -> int:
            """Sum of all root-to-leaf numbers below `node`, given the digits collected above it."""
            if not node:
                return 0
            number = prefix * 10 + node.val  # append this node's digit
            if not node.left and not node.right:
                return number  # a leaf completes one number
            return total(node.left, number) + total(node.right, number)

        return total(root, 0)

class Solution:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        best = 0

        def height(node: Optional[TreeNode]) -> int:
            """Number of nodes on the longest downward path starting at this node (0 for None)."""
            nonlocal best
            if not node:
                return 0
            left, right = height(node.left), height(node.right)
            best = max(best, left + right)  # edges on the longest path that bends at this node
            return 1 + max(left, right)  # a path going up can use only one of the two arms

        height(root)
        return best

class Solution:
    def countNodes(self, root: Optional[TreeNode]) -> int:
        def height(node: Optional[TreeNode]) -> int:
            """Number of levels, found by walking down the left edge (valid in a complete tree)."""
            h = 0
            while node:
                h += 1
                node = node.left
            return h

        if not root:
            return 0
        left, right = height(root.left), height(root.right)
        if left == right:
            # the left subtree is perfect with `left` levels: 2^left - 1 nodes, plus the root
            return (1 << left) + self.countNodes(root.right)
        # the last level ends inside the left subtree: the right subtree is perfect with `right` levels
        return (1 << right) + self.countNodes(root.left)

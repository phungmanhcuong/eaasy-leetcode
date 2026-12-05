class Solution:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        def height(node: Optional[TreeNode]) -> int:
            return 1 + max(height(node.left), height(node.right)) if node else 0

        if not root:
            return 0
        through = height(root.left) + height(root.right)  # longest path whose highest node is the root
        return max(through, self.diameterOfBinaryTree(root.left), self.diameterOfBinaryTree(root.right))

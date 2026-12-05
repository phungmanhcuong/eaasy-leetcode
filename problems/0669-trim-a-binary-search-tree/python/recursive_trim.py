class Solution:
    def trimBST(self, root: Optional[TreeNode], low: int, high: int) -> Optional[TreeNode]:
        if not root:
            return None
        if root.val < low:
            return self.trimBST(root.right, low, high)  # the node and its whole left subtree are too small
        if root.val > high:
            return self.trimBST(root.left, low, high)  # the node and its whole right subtree are too large
        root.left = self.trimBST(root.left, low, high)
        root.right = self.trimBST(root.right, low, high)
        return root

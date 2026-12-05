class Solution:
    def pruneTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        if not root:
            return None
        root.left = self.pruneTree(root.left)  # children first: their fate decides this node's
        root.right = self.pruneTree(root.right)
        if root.val == 0 and not root.left and not root.right:
            return None  # nothing but zeros here: remove the node
        return root

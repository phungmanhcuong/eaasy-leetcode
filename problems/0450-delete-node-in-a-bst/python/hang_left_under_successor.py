class Solution:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        if not root:
            return None
        if key < root.val:
            root.left = self.deleteNode(root.left, key)
            return root
        if key > root.val:
            root.right = self.deleteNode(root.right, key)
            return root
        if not root.left:
            return root.right
        if not root.right:
            return root.left
        smallest = root.right  # every key of the left subtree is smaller than this one
        while smallest.left:
            smallest = smallest.left
        smallest.left = root.left  # so the left subtree can hang there
        return root.right  # and the right subtree takes the node's place

class Solution:
    def deleteNode(self, root: Optional[TreeNode], key: int) -> Optional[TreeNode]:
        if not root:
            return None  # key not found
        if key < root.val:
            root.left = self.deleteNode(root.left, key)
        elif key > root.val:
            root.right = self.deleteNode(root.right, key)
        elif not root.left:
            return root.right  # zero or one child: the child (or None) takes the node's place
        elif not root.right:
            return root.left
        else:
            nxt = root.right  # inorder successor: the smallest key of the right subtree
            while nxt.left:
                nxt = nxt.left
            root.val = nxt.val  # take over its key ...
            root.right = self.deleteNode(root.right, nxt.val)  # ... and delete it below (it has no left child)
        return root

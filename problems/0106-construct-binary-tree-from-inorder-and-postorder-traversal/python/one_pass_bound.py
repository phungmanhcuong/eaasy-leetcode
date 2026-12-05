class Solution:
    def buildTree(self, inorder: List[int], postorder: List[int]) -> Optional[TreeNode]:
        post = reversed(postorder)
        pos = len(inorder) - 1  # next unused position in inorder, moving right to left

        def build(stop: Optional[int]) -> Optional[TreeNode]:
            """Builds a subtree that ends when inorder (read backwards) reaches the value `stop`."""
            nonlocal pos
            if pos < 0 or inorder[pos] == stop:
                return None
            root = TreeNode(next(post))
            root.right = build(root.val)
            pos -= 1  # step over the root in inorder
            root.left = build(stop)
            return root

        return build(None)

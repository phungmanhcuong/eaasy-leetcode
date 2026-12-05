class Solution:
    def buildTree(self, preorder: List[int], inorder: List[int]) -> Optional[TreeNode]:
        pre = iter(preorder)
        pos = 0  # next unused position in inorder

        def build(stop: Optional[int]) -> Optional[TreeNode]:
            """Builds a subtree that ends when inorder reaches the value `stop` (an ancestor's value)."""
            nonlocal pos
            if pos == len(inorder) or inorder[pos] == stop:
                return None  # this subtree is empty
            root = TreeNode(next(pre))
            root.left = build(root.val)  # the left subtree ends where inorder shows this root
            pos += 1  # step over the root in inorder
            root.right = build(stop)  # the right subtree ends where the parent's subtree ends
            return root

        return build(None)

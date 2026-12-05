class Solution:
    def buildTree(self, preorder: List[int], inorder: List[int]) -> Optional[TreeNode]:
        index = {value: i for i, value in enumerate(inorder)}
        roots = iter(preorder)  # preorder hands out the roots in the order they are needed

        def build(lo: int, hi: int) -> Optional[TreeNode]:
            """Builds the subtree whose nodes are inorder[lo..hi]."""
            if lo > hi:
                return None
            root = TreeNode(next(roots))  # preorder gives the root of this range
            mid = index[root.val]  # inorder splits the rest into left and right
            root.left = build(lo, mid - 1)  # the left subtree comes first in preorder
            root.right = build(mid + 1, hi)
            return root

        return build(0, len(inorder) - 1)

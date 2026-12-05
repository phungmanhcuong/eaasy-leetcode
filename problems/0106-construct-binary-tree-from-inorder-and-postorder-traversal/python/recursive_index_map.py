class Solution:
    def buildTree(self, inorder: List[int], postorder: List[int]) -> Optional[TreeNode]:
        index = {value: i for i, value in enumerate(inorder)}
        roots = reversed(postorder)  # postorder read backwards: root, then right subtree, then left

        def build(lo: int, hi: int) -> Optional[TreeNode]:
            if lo > hi:
                return None
            root = TreeNode(next(roots))
            mid = index[root.val]
            root.right = build(mid + 1, hi)  # read backwards, the RIGHT subtree comes first
            root.left = build(lo, mid - 1)
            return root

        return build(0, len(inorder) - 1)

class Solution:
    def constructFromPrePost(self, preorder: List[int], postorder: List[int]) -> Optional[TreeNode]:
        post_index = {v: i for i, v in enumerate(postorder)}

        def build(pre_lo: int, post_lo: int, size: int) -> Optional[TreeNode]:
            """The subtree whose preorder starts at pre_lo and whose postorder starts at post_lo."""
            if size == 0:
                return None
            node = TreeNode(preorder[pre_lo])
            if size == 1:
                return node
            # preorder[pre_lo + 1] is the root of the left subtree; in postorder it is that subtree's last value
            left_size = post_index[preorder[pre_lo + 1]] - post_lo + 1
            node.left = build(pre_lo + 1, post_lo, left_size)
            node.right = build(pre_lo + 1 + left_size, post_lo + left_size, size - 1 - left_size)
            return node

        return build(0, 0, len(preorder))

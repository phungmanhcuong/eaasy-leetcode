class Solution:
    def bstFromPreorder(self, preorder: List[int]) -> Optional[TreeNode]:
        index = 0

        def build(bound: float) -> Optional[TreeNode]:
            """Builds the subtree whose values must all be smaller than `bound`."""
            nonlocal index
            if index == len(preorder) or preorder[index] > bound:
                return None  # the next value belongs to an ancestor's right side
            node = TreeNode(preorder[index])
            index += 1
            node.left = build(node.val)  # everything smaller than this node
            node.right = build(bound)  # larger than the node, still below the inherited bound
            return node

        return build(inf)

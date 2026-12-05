class Solution:
    def subtreeWithAllDeepest(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        def visit(node: Optional[TreeNode]) -> Tuple[int, Optional[TreeNode]]:
            """(height, smallest subtree containing all the deepest nodes of this subtree)."""
            if not node:
                return 0, None
            left_height, left_node = visit(node.left)
            right_height, right_node = visit(node.right)
            if left_height == right_height:
                return left_height + 1, node  # deepest nodes on both sides: this node joins them
            if left_height > right_height:
                return left_height + 1, left_node  # all the deepest nodes are on the left
            return right_height + 1, right_node

        return visit(root)[1]

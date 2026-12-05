class Solution:
    def subtreeWithAllDeepest(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        depth = {}

        def measure(node: Optional[TreeNode], d: int) -> None:
            if node:
                depth[node] = d
                measure(node.left, d + 1)
                measure(node.right, d + 1)

        measure(root, 0)
        max_depth = max(depth.values())

        def lca(node: Optional[TreeNode]) -> Optional[TreeNode]:
            """Lowest common ancestor of the deepest nodes inside this subtree, or None if it has none."""
            if not node or depth[node] == max_depth:
                return node
            left, right = lca(node.left), lca(node.right)
            if left and right:
                return node  # deepest nodes in both subtrees
            return left or right

        return lca(root)

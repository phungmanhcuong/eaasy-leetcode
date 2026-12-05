class Solution:
    def tree2str(self, root: Optional[TreeNode]) -> str:
        parts = []

        def write(node: TreeNode) -> None:
            parts.append(str(node.val))
            if not node.left and not node.right:
                return  # a leaf needs no brackets at all
            parts.append("(")
            if node.left:
                write(node.left)
            parts.append(")")  # "()" stays when only the right child exists: it marks the missing left child
            if node.right:
                parts.append("(")
                write(node.right)
                parts.append(")")

        write(root)
        return "".join(parts)

class Solution:
    def flipEquiv(self, root1: Optional[TreeNode], root2: Optional[TreeNode]) -> bool:
        def canonical(node: Optional[TreeNode], out: List[int]) -> List[int]:
            """Preorder with the child of smaller value first; -1 marks an absent child."""
            if not node:
                out.append(-1)
                return out
            out.append(node.val)
            children = sorted((node.left, node.right), key=lambda c: c.val if c else -1)
            for child in children:
                canonical(child, out)
            return out

        return canonical(root1, []) == canonical(root2, [])

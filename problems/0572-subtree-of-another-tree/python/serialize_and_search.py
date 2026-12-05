class Solution:
    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        def write(node: Optional[TreeNode], out: List[str]) -> None:
            """Preorder with a marker for null children; every value starts with ',' so that 12 cannot match 2."""
            if not node:
                out.append(",#")
                return
            out.append(f",{node.val}")
            write(node.left, out)
            write(node.right, out)

        big, small = [], []
        write(root, big)
        write(subRoot, small)
        return "".join(small) in "".join(big)

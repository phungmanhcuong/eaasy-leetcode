class Solution:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> List[str]:
        res = []
        path = []

        def walk(node: Optional[TreeNode]) -> None:
            if not node:
                return
            path.append(str(node.val))  # step onto the node
            if not node.left and not node.right:
                res.append("->".join(path))  # a leaf completes one path
            else:
                walk(node.left)
                walk(node.right)
            path.pop()  # step back

        walk(root)
        return res

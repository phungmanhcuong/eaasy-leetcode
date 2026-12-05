class Solution:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> List[str]:
        res = []
        stack = [(root, str(root.val))]  # (node, the text of the path down to it)
        while stack:
            node, path = stack.pop()
            if not node.left and not node.right:
                res.append(path)
            if node.left:
                stack.append((node.left, f"{path}->{node.left.val}"))
            if node.right:
                stack.append((node.right, f"{path}->{node.right.val}"))
        return res

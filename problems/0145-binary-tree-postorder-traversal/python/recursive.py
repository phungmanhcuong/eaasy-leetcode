class Solution:
    def postorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        def walk(node: Optional[TreeNode]) -> None:
            if not node:
                return
            walk(node.left)
            walk(node.right)
            res.append(node.val)  # the node last

        walk(root)
        return res

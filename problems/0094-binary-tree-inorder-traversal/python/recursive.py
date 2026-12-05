class Solution:
    def inorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        def walk(node: Optional[TreeNode]) -> None:
            if not node:
                return
            walk(node.left)
            res.append(node.val)
            walk(node.right)

        walk(root)
        return res

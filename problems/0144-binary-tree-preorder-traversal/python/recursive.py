class Solution:
    def preorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        res = []

        def walk(node: Optional[TreeNode]) -> None:
            if not node:
                return
            res.append(node.val)  # the node first
            walk(node.left)
            walk(node.right)

        walk(root)
        return res

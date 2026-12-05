class Solution:
    def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        total = 0  # sum of all keys visited so far: every key greater than the next one visited

        def visit(node: Optional[TreeNode]) -> None:
            nonlocal total
            if not node:
                return
            visit(node.right)  # larger keys first
            total += node.val
            node.val = total  # the node's own key plus everything greater
            visit(node.left)

        visit(root)
        return root

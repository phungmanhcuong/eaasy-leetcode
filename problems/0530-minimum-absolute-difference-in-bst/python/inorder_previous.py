class Solution:
    def getMinimumDifference(self, root: Optional[TreeNode]) -> int:
        best = inf
        prev = None  # the previous value in sorted order

        def inorder(node: Optional[TreeNode]) -> None:
            nonlocal best, prev
            if not node:
                return
            inorder(node.left)
            if prev is not None:
                best = min(best, node.val - prev)  # neighbours in sorted order
            prev = node.val
            inorder(node.right)

        inorder(root)
        return best

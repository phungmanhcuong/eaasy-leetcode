class Solution:
    def maxPathSum(self, root: Optional[TreeNode]) -> int:
        best = -inf  # best path found anywhere in the tree

        def gain(node: Optional[TreeNode]) -> int:
            """Largest sum of a path that starts at `node` and goes only downwards (at least the node itself)."""
            nonlocal best
            if not node:
                return 0
            left = max(gain(node.left), 0)  # a negative arm is better left out
            right = max(gain(node.right), 0)
            best = max(best, node.val + left + right)  # the path that bends at this node
            return node.val + max(left, right)  # towards the parent only one arm can continue

        gain(root)
        return best

class Solution:
    def longestUnivaluePath(self, root: Optional[TreeNode]) -> int:
        best = 0

        def arm(node: Optional[TreeNode]) -> int:
            """Longest path (in edges) that starts at node, goes down, and keeps node's value."""
            nonlocal best
            if not node:
                return 0
            left = arm(node.left)  # computed for both children first: every node must be visited
            right = arm(node.right)
            left_arm = left + 1 if node.left and node.left.val == node.val else 0
            right_arm = right + 1 if node.right and node.right.val == node.val else 0
            best = max(best, left_arm + right_arm)  # the path that bends at this node
            return max(left_arm, right_arm)  # the parent can continue only one of the arms

        arm(root)
        return best

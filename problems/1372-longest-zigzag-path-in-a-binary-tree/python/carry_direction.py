class Solution:
    def longestZigZag(self, root: Optional[TreeNode]) -> int:
        best = 0
        stack = [(root, 0, False)]  # (node, length of the zigzag ending here, came from the left?)
        while stack:
            node, length, went_left = stack.pop()
            best = max(best, length)
            if node.left:
                # turning left after a right step extends the zigzag; otherwise it restarts with this edge
                stack.append((node.left, 1 if went_left else length + 1, True))
            if node.right:
                stack.append((node.right, length + 1 if went_left else 1, False))
        return best

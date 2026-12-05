class Solution:
    def maxAncestorDiff(self, root: Optional[TreeNode]) -> int:
        best = 0
        stack = [(root, root.val, root.val)]  # (node, smallest and largest value on the path from the root)
        while stack:
            node, low, high = stack.pop()
            low, high = min(low, node.val), max(high, node.val)
            best = max(best, high - low)  # the extremes of a path are an ancestor-descendant pair
            for child in (node.left, node.right):
                if child:
                    stack.append((child, low, high))
        return best

class Solution:
    def minDiffInBST(self, root: Optional[TreeNode]) -> int:
        best = inf
        prev = None
        stack = []
        node = root
        while node or stack:
            while node:  # go as far left as possible
                stack.append(node)
                node = node.left
            node = stack.pop()
            if prev is not None:
                best = min(best, node.val - prev)
            prev = node.val
            node = node.right
        return best

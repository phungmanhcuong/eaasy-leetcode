class Solution:
    def pseudoPalindromicPaths(self, root: Optional[TreeNode]) -> int:
        count = 0
        stack = [(root, 0)]  # (node, parity mask of the digits above it)
        while stack:
            node, mask = stack.pop()
            mask ^= 1 << node.val  # flip this digit's "odd count" bit
            if not node.left and not node.right:
                count += mask & (mask - 1) == 0  # at most one digit appears an odd number of times
                continue
            for child in (node.left, node.right):
                if child:
                    stack.append((child, mask))
        return count

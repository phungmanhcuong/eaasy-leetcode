class Solution:
    def countDominantNodes(self, root: Optional[TreeNode]) -> int:
        count = 0

        def max_of(node) -> float:  # largest value in the subtree; the tree is complete, so depth is small
            nonlocal count
            if not node:
                return -inf
            below = max(max_of(node.left), max_of(node.right))
            if node.val >= below:
                count += 1  # its own value is the largest
            return max(below, node.val)

        max_of(root)
        return count

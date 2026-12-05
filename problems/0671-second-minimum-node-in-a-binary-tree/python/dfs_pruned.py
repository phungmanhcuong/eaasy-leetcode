class Solution:
    def findSecondMinimumValue(self, root: Optional[TreeNode]) -> int:
        smallest = root.val

        def smallest_above(node: Optional[TreeNode]) -> float:
            """The smallest value in this subtree that is larger than the root's; inf if there is none."""
            if not node:
                return inf
            if node.val > smallest:
                return node.val  # everything below is at least node.val: no need to look further
            return min(smallest_above(node.left), smallest_above(node.right))

        best = smallest_above(root)
        return -1 if best == inf else best

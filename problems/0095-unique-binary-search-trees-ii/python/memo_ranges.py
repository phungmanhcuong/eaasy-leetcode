class Solution:
    def generateTrees(self, n: int) -> List[Optional[TreeNode]]:
        @cache
        def build(lo: int, hi: int) -> Tuple[Optional[TreeNode], ...]:
            if lo > hi:
                return (None,)
            return tuple(
                TreeNode(root, left, right)  # subtrees are shared between results
                for root in range(lo, hi + 1)
                for left in build(lo, root - 1)
                for right in build(root + 1, hi)
            )

        return list(build(1, n))

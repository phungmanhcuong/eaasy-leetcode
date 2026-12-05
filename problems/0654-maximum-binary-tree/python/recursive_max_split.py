class Solution:
    def constructMaximumBinaryTree(self, nums: List[int]) -> Optional[TreeNode]:
        def build(lo: int, hi: int) -> Optional[TreeNode]:
            if lo > hi:
                return None
            best = max(range(lo, hi + 1), key=nums.__getitem__)
            node = TreeNode(nums[best])  # the maximum of the range is its root
            node.left = build(lo, best - 1)
            node.right = build(best + 1, hi)
            return node

        return build(0, len(nums) - 1)

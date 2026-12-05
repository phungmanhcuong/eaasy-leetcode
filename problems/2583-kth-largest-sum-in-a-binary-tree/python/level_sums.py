class Solution:
    def kthLargestLevelSum(self, root: Optional[TreeNode], k: int) -> int:
        sums, level = [], [root]
        while level:
            sums.append(sum(v.val for v in level))
            level = [c for v in level for c in (v.left, v.right) if c]
        return sorted(sums, reverse=True)[k - 1] if len(sums) >= k else -1

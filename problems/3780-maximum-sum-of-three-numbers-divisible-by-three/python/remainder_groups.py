class Solution:
    def maximumSum(self, nums: List[int]) -> int:
        groups = [sorted((x for x in nums if x % 3 == r), reverse=True) for r in range(3)]  # largest first
        best = max((sum(g[:3]) for g in groups if len(g) >= 3), default=0)  # three with the same remainder
        if all(groups):
            best = max(best, groups[0][0] + groups[1][0] + groups[2][0])  # one of each
        return best

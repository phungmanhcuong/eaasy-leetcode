class Solution:
    def maximumLength(self, nums: List[int], k: int) -> int:
        best = [[0] * k for _ in range(k)]  # best[a][b]: ends with remainder b, the one before had remainder a
        ans = 0
        for x in nums:
            r = x % k
            for a in range(k):
                best[a][r] = best[r][a] + 1  # it alternates ..., r, a, r
                ans = max(ans, best[a][r])
        return ans

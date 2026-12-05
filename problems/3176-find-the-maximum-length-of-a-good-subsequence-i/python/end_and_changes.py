class Solution:
    def maximumLength(self, nums: List[int], k: int) -> int:
        n = len(nums)
        best = [[1] * (k + 1) for _ in range(n)]  # best[i][j]: ends at i, j changes used
        for i in range(n):
            for j in range(k + 1):
                for p in range(i):
                    if nums[p] == nums[i]:
                        best[i][j] = max(best[i][j], best[p][j] + 1)  # no change needed
                    elif j:
                        best[i][j] = max(best[i][j], best[p][j - 1] + 1)  # one more change
        return max(max(row) for row in best)

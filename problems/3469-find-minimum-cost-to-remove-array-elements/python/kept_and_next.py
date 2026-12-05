class Solution:
    def minCost(self, nums: List[int]) -> int:
        n = len(nums)
        if n <= 2:
            return max(nums)
        # best[i][j]: least cost when the array is nums[j] followed by nums[i..]
        best = [[0] * n for _ in range(n + 2)]
        for i in range(n, 0, -1):
            for j in range(i):
                if i == n:
                    best[i][j] = nums[j]  # only the kept number is left
                elif i == n - 1:
                    best[i][j] = max(nums[j], nums[i])  # two left: remove both
                else:
                    a, b, c = nums[j], nums[i], nums[i + 1]
                    best[i][j] = min(max(b, c) + best[i + 2][j],  # keep a
                                     max(a, c) + best[i + 2][i],  # keep b
                                     max(a, b) + best[i + 2][i + 1])  # keep c
        return best[1][0]

class Solution:
    def jump(self, nums: List[int]) -> int:
        n = len(nums)
        best = [inf] * n  # best[i]: fewest jumps to reach index i
        best[0] = 0
        for i in range(n):
            for j in range(i + 1, min(n - 1, i + nums[i]) + 1):
                if best[i] + 1 < best[j]:
                    best[j] = best[i] + 1
        return best[n - 1]

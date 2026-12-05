class Solution:
    def maximumJumps(self, nums: List[int], target: int) -> int:
        n = len(nums)
        most = [-1] * n  # most jumps to reach each index; -1 = cannot reach
        most[0] = 0
        for j in range(1, n):
            for i in range(j):
                if most[i] >= 0 and abs(nums[j] - nums[i]) <= target:
                    most[j] = max(most[j], most[i] + 1)  # jump from i to j
        return most[-1]

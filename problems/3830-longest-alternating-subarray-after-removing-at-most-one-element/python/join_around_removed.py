class Solution:
    def longestAlternating(self, nums: List[int]) -> int:
        n = len(nums)

        def sign(x: int) -> int:
            return (x > 0) - (x < 0)

        end = [1] * n  # longest alternating run ending at i
        for i in range(1, n):
            if nums[i] == nums[i - 1]:
                end[i] = 1
            elif end[i - 1] >= 2 and sign(nums[i - 1] - nums[i - 2]) != sign(nums[i] - nums[i - 1]):
                end[i] = end[i - 1] + 1  # the direction flips: the run goes on
            else:
                end[i] = 2
        start = [1] * n  # longest alternating run starting at i
        for i in range(n - 2, -1, -1):
            if nums[i] == nums[i + 1]:
                start[i] = 1
            elif start[i + 1] >= 2 and sign(nums[i + 1] - nums[i]) != sign(nums[i + 2] - nums[i + 1]):
                start[i] = start[i + 1] + 1
            else:
                start[i] = 2
        best = max(end)
        for i in range(1, n - 1):  # remove nums[i]
            mid = sign(nums[i + 1] - nums[i - 1])  # the new comparison across the gap
            if mid == 0:
                continue
            left = 1 if end[i - 1] >= 2 and sign(nums[i - 1] - nums[i - 2]) == mid else end[i - 1]
            right = 1 if start[i + 1] >= 2 and sign(nums[i + 2] - nums[i + 1]) == mid else start[i + 1]
            best = max(best, left + right)
        return best

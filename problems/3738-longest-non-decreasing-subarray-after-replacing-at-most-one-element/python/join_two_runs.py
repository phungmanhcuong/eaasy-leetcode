class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        n = len(nums)
        end_here, start_here = [1] * n, [1] * n  # non-decreasing runs ending / starting at i
        for i in range(1, n):
            if nums[i - 1] <= nums[i]:
                end_here[i] = end_here[i - 1] + 1
        for i in range(n - 2, -1, -1):
            if nums[i] <= nums[i + 1]:
                start_here[i] = start_here[i + 1] + 1
        best = 1
        for i in range(n):  # replace nums[i]
            left = end_here[i - 1] if i > 0 else 0
            right = start_here[i + 1] if i + 1 < n else 0
            best = max(best, max(left, right) + 1)  # extend one side
            if 0 < i < n - 1 and nums[i - 1] <= nums[i + 1]:
                best = max(best, left + 1 + right)  # a value between joins both sides
        return best

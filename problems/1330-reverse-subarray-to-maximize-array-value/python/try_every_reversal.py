class Solution:
    def maxValueAfterReverse(self, nums: List[int]) -> int:
        n = len(nums)
        base = sum(abs(a - b) for a, b in zip(nums, nums[1:]))
        best = 0
        for l in range(n):
            for r in range(l + 1, n):
                # reversing nums[l..r] only changes the pairs (l-1, l) and (r, r+1)
                change = 0
                if l > 0:
                    change += abs(nums[l - 1] - nums[r]) - abs(nums[l - 1] - nums[l])
                if r + 1 < n:
                    change += abs(nums[l] - nums[r + 1]) - abs(nums[r] - nums[r + 1])
                best = max(best, change)
        return base + best

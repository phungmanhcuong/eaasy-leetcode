class Solution:
    def longestConsecutive(self, nums: List[int]) -> int:
        if not nums:
            return 0
        nums.sort()
        best = run = 1
        for i in range(1, len(nums)):
            if nums[i] == nums[i - 1]:
                continue  # a duplicate neither extends nor breaks the run
            run = run + 1 if nums[i] == nums[i - 1] + 1 else 1
            best = max(best, run)
        return best

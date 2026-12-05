class Solution:
    def minOperations(self, nums: List[int], x: int) -> int:
        target = sum(nums) - x  # the middle block must sum to total - x
        if target < 0:
            return -1
        best = -1  # longest middle block with that sum
        total = left = 0
        for right, v in enumerate(nums):
            total += v
            while total > target:  # positive numbers: shrinking always lowers the sum
                total -= nums[left]
                left += 1
            if total == target:
                best = max(best, right - left + 1)
        return -1 if best == -1 else len(nums) - best  # everything outside the middle block is removed

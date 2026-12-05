class Solution:
    def dominantIndices(self, nums: List[int]) -> int:
        n, total, count = len(nums), 0, 0  # total: sum of the numbers after i
        for i in range(n - 1, -1, -1):
            if i < n - 1 and nums[i] * (n - 1 - i) > total:  # bigger than the average after it
                count += 1
            total += nums[i]
        return count

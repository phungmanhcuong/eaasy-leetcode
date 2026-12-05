class Solution:
    def waysToSplitArray(self, nums: List[int]) -> int:
        total, left, ways = sum(nums), 0, 0
        for x in nums[:-1]:  # the right part must not be empty
            left += x
            ways += left >= total - left
        return ways

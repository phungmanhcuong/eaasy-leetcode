class Solution:
    def subarraySum(self, nums: List[int]) -> int:
        prefix = [0, *accumulate(nums)]
        return sum(prefix[i + 1] - prefix[max(0, i - x)] for i, x in enumerate(nums))

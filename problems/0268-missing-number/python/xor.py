class Solution:
    def missingNumber(self, nums: List[int]) -> int:
        res = len(nums)  # start with n: the one index that the loop does not visit
        for i, x in enumerate(nums):
            res ^= i ^ x  # every number present cancels against its own value among 0..n
        return res

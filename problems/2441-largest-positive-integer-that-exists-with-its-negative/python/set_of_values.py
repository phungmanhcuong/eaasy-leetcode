class Solution:
    def findMaxK(self, nums: List[int]) -> int:
        seen = set(nums)
        return max((x for x in nums if x > 0 and -x in seen), default=-1)

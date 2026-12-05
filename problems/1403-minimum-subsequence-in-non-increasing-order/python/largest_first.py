class Solution:
    def minSubsequence(self, nums: List[int]) -> List[int]:
        rest = sum(nums)
        taken = 0
        res = []
        for x in sorted(nums, reverse=True):  # largest first
            if taken > rest:
                break
            taken += x
            rest -= x
            res.append(x)
        return res

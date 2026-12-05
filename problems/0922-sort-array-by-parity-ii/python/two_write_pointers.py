class Solution:
    def sortArrayByParityII(self, nums: List[int]) -> List[int]:
        res = [0] * len(nums)
        res[::2] = [x for x in nums if x % 2 == 0]  # even values to the even indices
        res[1::2] = [x for x in nums if x % 2 == 1]  # odd values to the odd indices
        return res

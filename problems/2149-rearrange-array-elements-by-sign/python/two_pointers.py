class Solution:
    def rearrangeArray(self, nums: List[int]) -> List[int]:
        res = [0] * len(nums)
        res[0::2] = [x for x in nums if x > 0]  # positives on even places, in order
        res[1::2] = [x for x in nums if x < 0]  # negatives on odd places, in order
        return res

class Solution:
    def sortEvenOdd(self, nums: List[int]) -> List[int]:
        res = nums[:]
        res[0::2] = sorted(nums[0::2])  # even places: smallest first
        res[1::2] = sorted(nums[1::2], reverse=True)  # odd places: largest first
        return res

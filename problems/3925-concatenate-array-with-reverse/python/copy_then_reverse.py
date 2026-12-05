class Solution:
    def concatWithReverse(self, nums: List[int]) -> List[int]:
        return nums + nums[::-1]  # the second half is reversed

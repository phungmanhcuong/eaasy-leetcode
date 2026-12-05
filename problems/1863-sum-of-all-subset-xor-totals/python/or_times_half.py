class Solution:
    def subsetXORSum(self, nums: List[int]) -> int:
        any_bits = 0
        for x in nums:
            any_bits |= x  # every bit that appears somewhere
        return any_bits << (len(nums) - 1)  # each such bit is set in half of the 2^n subsets

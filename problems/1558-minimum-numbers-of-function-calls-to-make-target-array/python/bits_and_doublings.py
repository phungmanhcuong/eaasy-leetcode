class Solution:
    def minOperations(self, nums: List[int]) -> int:
        adds = sum(x.bit_count() for x in nums)  # every 1 bit needs one "+1"
        longest = max(x.bit_length() for x in nums)  # the most bits any number has
        return adds + max(0, longest - 1)  # doublings are shared by the whole array

class Solution:
    def maximumXOR(self, nums: List[int]) -> int:
        return reduce(lambda a, b: a | b, nums)  # each bit present anywhere can be kept in exactly one number

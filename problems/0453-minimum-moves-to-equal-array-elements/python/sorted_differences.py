class Solution:
    def minMoves(self, nums: List[int]) -> int:
        ordered = sorted(nums)
        return sum(x - ordered[0] for x in ordered)  # every element must come down to the smallest one

class Solution:
    def returnToBoundaryCount(self, nums: List[int]) -> int:
        return sum(1 for p in accumulate(nums) if p == 0)  # back on the boundary

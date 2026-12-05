class Solution:
    def xorBeauty(self, nums: List[int]) -> int:
        x = 0
        for v in nums:
            x ^= v  # everything else cancels in pairs
        return x

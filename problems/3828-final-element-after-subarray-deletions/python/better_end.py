class Solution:
    def finalElement(self, nums: List[int]) -> int:
        return max(nums[0], nums[-1])  # Alice keeps the better end right away

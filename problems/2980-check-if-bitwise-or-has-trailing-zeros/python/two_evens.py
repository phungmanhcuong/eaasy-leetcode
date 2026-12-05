class Solution:
    def hasTrailingZeros(self, nums: List[int]) -> bool:
        return sum(1 for x in nums if x % 2 == 0) >= 2  # the OR of two even numbers is even

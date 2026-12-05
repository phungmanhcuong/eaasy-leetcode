class Solution:
    def averageValue(self, nums: List[int]) -> int:
        chosen = [x for x in nums if x % 6 == 0]  # even and divisible by 3
        return sum(chosen) // len(chosen) if chosen else 0

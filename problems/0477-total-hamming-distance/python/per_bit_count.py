class Solution:
    def totalHammingDistance(self, nums: List[int]) -> int:
        n = len(nums)
        total = 0
        for bit in range(31):
            ones = sum(x >> bit & 1 for x in nums)
            total += ones * (n - ones)  # every (1, 0) pair differs in this position
        return total

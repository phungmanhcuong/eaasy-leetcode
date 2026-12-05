class Solution:
    def sumOfPower(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        total = min_sum = 0  # min_sum: sum over earlier numbers of (number * groups it is the minimum of)
        for x in sorted(nums):
            total = (total + x * x * (x + min_sum)) % mod  # x as the max: alone, or with an earlier minimum
            min_sum = (min_sum * 2 + x) % mod  # every earlier choice doubles; x itself can now be a minimum
        return total

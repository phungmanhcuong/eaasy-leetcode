class Solution:
    def sumSubseqWidths(self, nums: List[int]) -> int:
        mod = 1_000_000_007
        a = sorted(nums)
        total = 0
        power = 1  # 2^i
        for small, large in zip(a, reversed(a)):
            # the coefficient 2^i multiplies a[i] with a plus sign and a[n-1-i] with a minus sign
            total = (total + (small - large) * power) % mod
            power = power * 2 % mod
        return total

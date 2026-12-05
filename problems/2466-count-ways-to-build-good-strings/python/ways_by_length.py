class Solution:
    def countGoodStrings(self, low: int, high: int, zero: int, one: int) -> int:
        mod = 1_000_000_007
        ways = [1] + [0] * high  # ways[length]: strings of exactly this length
        for length in range(1, high + 1):
            if length >= zero:
                ways[length] += ways[length - zero]  # ends with a block of zeros
            if length >= one:
                ways[length] += ways[length - one]  # ends with a block of ones
            ways[length] %= mod
        return sum(ways[low : high + 1]) % mod

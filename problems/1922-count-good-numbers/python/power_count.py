class Solution:
    def countGoodNumbers(self, n: int) -> int:
        mod = 1_000_000_007
        even, odd = (n + 1) // 2, n // 2  # 5 even digits for even positions, 4 prime digits for odd ones
        return pow(5, even, mod) * pow(4, odd, mod) % mod

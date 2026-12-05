class Solution:
    def sumOfNumbers(self, l: int, r: int, k: int) -> int:
        mod = 10**9 + 7
        m = r - l + 1  # allowed digits
        digit_sum = (l + r) * m // 2
        repunit = (pow(10, k, mod) - 1) * pow(9, mod - 2, mod) % mod  # 111...1 with k ones
        return digit_sum * pow(m, k - 1, mod) % mod * repunit % mod

class Solution:
    def pivotInteger(self, n: int) -> int:
        total = n * (n + 1) // 2  # x^2 must equal this
        x = isqrt(total)
        return x if x * x == total else -1

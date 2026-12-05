class Solution:
    def arrangeCoins(self, n: int) -> int:
        # k^2 + k - 2n <= 0  =>  k <= (-1 + sqrt(1 + 8n)) / 2, computed exactly with the integer square root
        return (isqrt(8 * n + 1) - 1) // 2

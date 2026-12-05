class Solution:
    def countCommas(self, n: int) -> int:
        total, t = 0, 1000
        while t <= n:
            total += n - t + 1  # numbers from t to n have this comma
            t *= 1000
        return total

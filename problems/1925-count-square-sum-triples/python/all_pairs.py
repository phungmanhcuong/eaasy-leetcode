class Solution:
    def countTriples(self, n: int) -> int:
        count = 0
        for a in range(1, n + 1):
            for b in range(1, n + 1):
                c = isqrt(a * a + b * b)
                if c <= n and c * c == a * a + b * b:
                    count += 1  # (a, b) and (b, a) both count
        return count

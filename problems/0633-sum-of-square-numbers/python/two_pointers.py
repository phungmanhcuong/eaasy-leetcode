class Solution:
    def judgeSquareSum(self, c: int) -> bool:
        a, b = 0, isqrt(c)
        while a <= b:
            total = a * a + b * b
            if total == c:
                return True
            if total < c:
                a += 1  # too small: only a larger a can help
            else:
                b -= 1  # too large: only a smaller b can help
        return False

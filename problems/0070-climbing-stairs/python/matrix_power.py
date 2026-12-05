class Solution:
    def climbStairs(self, n: int) -> int:
        def multiply(a, b):
            return (
                (a[0][0] * b[0][0] + a[0][1] * b[1][0], a[0][0] * b[0][1] + a[0][1] * b[1][1]),
                (a[1][0] * b[0][0] + a[1][1] * b[1][0], a[1][0] * b[0][1] + a[1][1] * b[1][1]),
            )

        # ways(n) = (M^n)[0][0] with M = [[1, 1], [1, 0]]
        result = ((1, 0), (0, 1))  # identity
        base = ((1, 1), (1, 0))
        while n:
            if n & 1:
                result = multiply(result, base)
            base = multiply(base, base)
            n >>= 1
        return result[0][0]

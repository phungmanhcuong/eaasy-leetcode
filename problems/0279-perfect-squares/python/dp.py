class Solution:
    def numSquares(self, n: int) -> int:
        squares = [k * k for k in range(1, isqrt(n) + 1)]
        best = [0] * (n + 1)  # best[x]: fewest squares that add up to x
        for x in range(1, n + 1):
            fewest = x  # 1 + 1 + ... + 1 always works
            for sq in squares:
                if sq > x:
                    break
                if best[x - sq] + 1 < fewest:  # the last square used is sq
                    fewest = best[x - sq] + 1
            best[x] = fewest
        return best[n]

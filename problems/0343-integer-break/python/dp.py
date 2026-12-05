class Solution:
    def integerBreak(self, n: int) -> int:
        best = [0] * (n + 1)  # best[i]: largest product from breaking i into at least two parts
        best[1] = 1
        for i in range(2, n + 1):
            # the remainder is either kept whole or broken further
            best[i] = max(first * max(i - first, best[i - first]) for first in range(1, i))
        return best[n]

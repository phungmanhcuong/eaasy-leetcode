class Solution:
    def maxScore(self, a: List[int], b: List[int]) -> int:
        best = [0, -inf, -inf, -inf, -inf]  # best[j]: a[0..j-1] already used
        for x in b:
            for j in range(4, 0, -1):  # high stages first, so x is used at most once
                best[j] = max(best[j], best[j - 1] + a[j - 1] * x)
        return best[4]

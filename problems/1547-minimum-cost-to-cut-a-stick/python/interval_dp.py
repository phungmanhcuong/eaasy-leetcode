class Solution:
    def minCost(self, n: int, cuts: List[int]) -> int:
        p = [0] + sorted(cuts) + [n]  # the stick's two ends and every cut point
        size = len(p)
        best = [[0] * size for _ in range(size)]  # best[i][j]: make every cut strictly between p[i] and p[j]
        for gap in range(2, size):  # shorter pieces first
            for i in range(size - gap):
                j = i + gap
                # cut at p[k] first: that cut costs the piece's length
                best[i][j] = p[j] - p[i] + min(best[i][k] + best[k][j] for k in range(i + 1, j))
        return best[0][size - 1]

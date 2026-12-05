class Solution:
    def minCost(self, m: int, n: int, waitCost: List[List[int]]) -> int:
        best = [0] * n  # best[j]: cheapest way to stand on (i, j) and finish its wait
        for i in range(m):
            for j in range(n):
                if i == 0 and j == 0:
                    before = 0  # the start: we are already there
                elif i == 0:
                    before = best[j - 1]
                elif j == 0:
                    before = best[j]
                else:
                    before = min(best[j], best[j - 1])
                middle = (i, j) not in ((0, 0), (m - 1, n - 1))
                best[j] = before + (i + 1) * (j + 1) + (waitCost[i][j] if middle else 0)  # wait on middle cells
        return best[n - 1]

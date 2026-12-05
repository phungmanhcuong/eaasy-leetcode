class Solution:
    def minDistance(self, houses: List[int], k: int) -> int:
        h = sorted(houses)
        n = len(h)
        cost = [[0] * n for _ in range(n)]  # cost[i][j]: one mailbox (at the median) for houses i..j
        for i in range(n - 1, -1, -1):
            for j in range(i + 1, n):
                cost[i][j] = cost[i + 1][j - 1] + h[j] - h[i]  # the outer pair adds its full spread
        best = [[inf] * (n + 1) for _ in range(k + 1)]  # best[m][i]: first i houses served by m mailboxes
        best[0][0] = 0
        for m in range(1, k + 1):
            for i in range(1, n + 1):
                for start in range(m - 1, i):  # the last mailbox serves houses start..i-1
                    best[m][i] = min(best[m][i], best[m - 1][start] + cost[start][i - 1])
        return best[k][n]

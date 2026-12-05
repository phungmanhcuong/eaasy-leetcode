class Solution:
    def minDays(self, n: int) -> int:
        tri = []  # (points of a k-day streak, k + 1 days including the skip after it)
        k = 1
        while k * (k + 1) // 2 <= n:
            tri.append((k * (k + 1) // 2, k + 1))
            k += 1
        best = [0] * (n + 1)  # fewest days for exactly v points, counting a skip after every streak
        for v in range(1, n + 1):
            best[v] = min(best[v - t] + c for t, c in tri if t <= v)  # the last streak
        return best[n] - 1  # no skip is needed after the last streak

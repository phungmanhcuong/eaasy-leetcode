class Solution:
    def maxBuilding(self, n: int, restrictions: List[List[int]]) -> int:
        lim = sorted([[1, 0]] + [list(r) for r in restrictions])  # building 1 must have height 0
        for i in range(1, len(lim)):  # no higher than the limit before plus the distance
            lim[i][1] = min(lim[i][1], lim[i - 1][1] + lim[i][0] - lim[i - 1][0])
        for i in range(len(lim) - 2, -1, -1):  # ... nor than the limit after plus the distance
            lim[i][1] = min(lim[i][1], lim[i + 1][1] + lim[i + 1][0] - lim[i][0])
        best = 0
        for (x1, h1), (x2, h2) in zip(lim, lim[1:]):
            best = max(best, (h1 + h2 + x2 - x1) // 2)  # climb from both ends: they meet at this height
        x, h = lim[-1]
        return max(best, h + n - x)  # after the last limit, keep climbing

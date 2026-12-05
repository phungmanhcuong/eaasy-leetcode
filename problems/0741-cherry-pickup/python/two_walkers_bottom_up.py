class Solution:
    def cherryPickup(self, grid: List[List[int]]) -> int:
        n = len(grid)
        none = -inf
        # dp[r1][r2]: most cherries when both walkers have made t steps and stand in rows r1 and r2
        dp = [[none] * n for _ in range(n)]
        dp[0][0] = grid[0][0]
        for t in range(1, 2 * (n - 1) + 1):
            nxt = [[none] * n for _ in range(n)]
            for r1 in range(max(0, t - (n - 1)), min(n - 1, t) + 1):
                c1 = t - r1  # after t steps: row + column = t
                if grid[r1][c1] < 0:
                    continue
                for r2 in range(r1, min(n - 1, t) + 1):  # by symmetry keep r1 <= r2
                    c2 = t - r2
                    if grid[r2][c2] < 0:
                        continue
                    # each walker came from above (row - 1) or from the left (same row)
                    best = none
                    for p1 in (r1 - 1, r1):
                        for p2 in (r2 - 1, r2):
                            if 0 <= p1 <= p2 and dp[p1][p2] > best:
                                best = dp[p1][p2]
                    if best == none:
                        continue
                    best += grid[r1][c1]
                    if r1 != r2:
                        best += grid[r2][c2]  # the same cell is picked only once
                    nxt[r1][r2] = best
            dp = nxt
        return max(0, dp[n - 1][n - 1])

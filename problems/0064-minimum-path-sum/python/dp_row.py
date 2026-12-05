class Solution:
    def minPathSum(self, grid: List[List[int]]) -> int:
        n = len(grid[0])
        cost = [inf] * n  # cost[c]: cheapest path to column c of the current row
        cost[0] = 0  # lets the first cell be handled like every other one
        for row in grid:
            cost[0] += row[0]  # first column: only from above
            for c in range(1, n):
                cost[c] = min(cost[c], cost[c - 1]) + row[c]  # from above or from the left
        return cost[n - 1]

class Solution:
    def minPathCost(self, grid: List[List[int]], moveCost: List[List[int]]) -> int:
        cost = grid[0][:]  # cheapest path ending at each cell of the current row
        for r in range(1, len(grid)):
            cost = [min(cost[a] + moveCost[grid[r - 1][a]][b] for a in range(len(cost))) + grid[r][b]  # by value
                    for b in range(len(grid[r]))]
        return min(cost)

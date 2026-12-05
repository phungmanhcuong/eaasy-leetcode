class Solution:
    def minCost(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        row = [set() for _ in range(n)]  # reachable XORs for each cell of the current row
        for i in range(m):
            for j in range(n):
                came = {0} if i == 0 and j == 0 else set()  # XORs that can arrive here, before this cell
                if i > 0:
                    came |= row[j]  # from above
                if j > 0:
                    came |= row[j - 1]  # from the left
                v = grid[i][j]
                row[j] = {x ^ v for x in came}
        return min(row[-1])

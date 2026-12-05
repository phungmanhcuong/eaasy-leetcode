class Solution:
    def sortMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        n = len(grid)
        for d in range(-(n - 1), n):  # d = i - j names the diagonal
            cells = [(i, i - d) for i in range(max(0, d), n) if i - d < n]
            vals = sorted((grid[i][j] for i, j in cells), reverse=d >= 0)  # bottom-left part: largest first
            for (i, j), v in zip(cells, vals):
                grid[i][j] = v
        return grid

class Solution:
    def maxSum(self, grid: List[List[int]]) -> int:
        best = 0
        for r in range(len(grid) - 2):
            for c in range(len(grid[0]) - 2):
                top, bottom = sum(grid[r][c : c + 3]), sum(grid[r + 2][c : c + 3])
                best = max(best, top + grid[r + 1][c + 1] + bottom)  # top row, middle cell, bottom row
        return best

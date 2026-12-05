class Solution:
    def checkXMatrix(self, grid: List[List[int]]) -> bool:
        n = len(grid)
        return all((r == c or r + c == n - 1) == (grid[r][c] != 0)  # non-zero exactly on the diagonals
                   for r in range(n) for c in range(n))

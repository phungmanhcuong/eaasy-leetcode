class Solution:
    def largestLocal(self, grid: List[List[int]]) -> List[List[int]]:
        n = len(grid)
        return [[max(grid[i][j] for i in range(r, r + 3) for j in range(c, c + 3))  # the block starting at (r, c)
                 for c in range(n - 2)] for r in range(n - 2)]

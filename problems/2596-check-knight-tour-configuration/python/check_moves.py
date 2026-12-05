class Solution:
    def checkValidGrid(self, grid: List[List[int]]) -> bool:
        n = len(grid)
        at = [None] * (n * n)  # where each step happens
        for r in range(n):
            for c in range(n):
                at[grid[r][c]] = (r, c)
        if at[0] != (0, 0):
            return False  # the knight starts at the top-left
        return all(abs(a[0] - b[0]) * abs(a[1] - b[1]) == 2 for a, b in zip(at, at[1:]))  # moves of 1 and 2

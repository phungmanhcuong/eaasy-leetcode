class Solution:
    def maxMoves(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        reach = [True] * m  # reachable cells in the current column; we may start anywhere
        for c in range(1, n):
            reach = [any(0 <= p < m and reach[p] and grid[p][c - 1] < grid[r][c] for p in (r - 1, r, r + 1))
                     for r in range(m)]  # a strictly bigger cell one step to the right
            if not any(reach):
                return c - 1  # nothing in this column can be reached
        return n - 1

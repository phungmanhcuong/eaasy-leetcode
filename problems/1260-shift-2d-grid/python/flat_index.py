class Solution:
    def shiftGrid(self, grid: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(grid), len(grid[0])
        flat = [v for row in grid for v in row]
        k %= m * n  # whole turns change nothing
        flat = flat[-k:] + flat[:-k] if k else flat  # the last k cells move to the front
        return [flat[r * n : (r + 1) * n] for r in range(m)]

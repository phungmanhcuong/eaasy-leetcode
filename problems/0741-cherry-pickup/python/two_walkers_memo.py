class Solution:
    def cherryPickup(self, grid: List[List[int]]) -> int:
        n = len(grid)

        @cache
        def best(r1: int, c1: int, r2: int) -> float:
            """Most cherries the two walkers still collect from (r1, c1) and (r2, c2), c2 = r1 + c1 - r2."""
            c2 = r1 + c1 - r2
            if r1 >= n or c1 >= n or r2 >= n or c2 >= n or grid[r1][c1] < 0 or grid[r2][c2] < 0:
                return -inf
            if r1 == n - 1 and c1 == n - 1:
                return grid[r1][c1]  # both are at the end (same number of steps)
            here = grid[r1][c1] + (grid[r2][c2] if r1 != r2 else 0)
            return here + max(best(r1 + 1, c1, r2 + 1), best(r1 + 1, c1, r2),
                              best(r1, c1 + 1, r2 + 1), best(r1, c1 + 1, r2))

        return max(0, best(0, 0, 0))

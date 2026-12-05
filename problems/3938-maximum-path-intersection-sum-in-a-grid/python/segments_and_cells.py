class Solution:
    def maxScore(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        def best_run(line: List[int]) -> float:
            """Largest sum of a run of at least 2 neighbouring cells."""
            end1, end2, best = line[0], -inf, -inf  # best run ending here: any length / length >= 2
            for v in line[1:]:
                end2 = max(end2, end1) + v
                end1 = max(end1, 0) + v
                best = max(best, end2)
            return best

        best = max(best_run(row) for row in grid)
        best = max(best, max(best_run([grid[r][c] for r in range(m)]) for c in range(n)))
        for r in range(1, m - 1):  # a single cell away from the border
            for c in range(1, n - 1):
                best = max(best, grid[r][c])
        return best

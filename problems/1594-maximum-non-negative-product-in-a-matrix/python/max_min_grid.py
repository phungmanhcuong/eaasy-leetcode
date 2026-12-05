class Solution:
    def maxProductPath(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        hi = [[0] * n for _ in range(m)]  # largest product of a path to this cell
        lo = [[0] * n for _ in range(m)]  # smallest product of a path to this cell
        for r in range(m):
            for c in range(n):
                v = grid[r][c]
                if r == 0 and c == 0:
                    hi[r][c] = lo[r][c] = v
                    continue
                ins = [(hi[r - 1][c], lo[r - 1][c])] if r else []
                ins += [(hi[r][c - 1], lo[r][c - 1])] if c else []
                candidates = [x * v for pair in ins for x in pair]  # a negative v swaps largest and smallest
                hi[r][c], lo[r][c] = max(candidates), min(candidates)
        best = hi[-1][-1]
        return -1 if best < 0 else best % 1_000_000_007

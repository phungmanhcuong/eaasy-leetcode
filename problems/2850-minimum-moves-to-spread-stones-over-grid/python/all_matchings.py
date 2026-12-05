class Solution:
    def minimumMoves(self, grid: List[List[int]]) -> int:
        extra, empty = [], []  # one entry per stone that must move; cells with no stone
        for r in range(3):
            for c in range(3):
                if grid[r][c] == 0:
                    empty.append((r, c))
                extra += [(r, c)] * (grid[r][c] - 1) if grid[r][c] > 1 else []
        return min((sum(abs(a - c) + abs(b - d) for (a, b), (c, d) in zip(extra, order))
                    for order in permutations(empty)), default=0)  # try every matching

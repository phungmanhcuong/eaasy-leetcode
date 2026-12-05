class Solution:
    def minimumOperationsToWriteY(self, grid: List[List[int]]) -> int:
        n = len(grid)
        c = n // 2  # the centre
        on_y, off_y = Counter(), Counter()
        for r in range(n):
            for col in range(n):
                is_y = (r <= c and col in (r, n - 1 - r)) or (r > c and col == c)
                (on_y if is_y else off_y)[grid[r][col]] += 1
        y_cells, other_cells = sum(on_y.values()), sum(off_y.values())
        return min((y_cells - on_y[a]) + (other_cells - off_y[b])
                   for a in range(3) for b in range(3) if a != b)  # value on the Y, value elsewhere

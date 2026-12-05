class NeighborSum:
    def __init__(self, grid: List[List[int]]):
        self.grid = grid
        self.where = {v: (i, j) for i, row in enumerate(grid) for j, v in enumerate(row)}  # value -> position

    def _sum(self, value: int, dirs) -> int:
        n = len(self.grid)
        r, c = self.where[value]
        return sum(self.grid[r + dr][c + dc] for dr, dc in dirs
                   if 0 <= r + dr < n and 0 <= c + dc < n)  # only neighbours inside the grid

    def adjacentSum(self, value: int) -> int:
        return self._sum(value, ((-1, 0), (1, 0), (0, -1), (0, 1)))

    def diagonalSum(self, value: int) -> int:
        return self._sum(value, ((-1, -1), (-1, 1), (1, -1), (1, 1)))

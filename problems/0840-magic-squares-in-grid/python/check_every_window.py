class Solution:
    def numMagicSquaresInside(self, grid: List[List[int]]) -> int:
        def is_magic(r: int, c: int) -> bool:
            if grid[r + 1][c + 1] != 5:
                return False  # the centre of every 3 x 3 magic square of 1..9 is 5
            rows = [grid[r + i][c:c + 3] for i in range(3)]
            if sorted(v for row in rows for v in row) != list(range(1, 10)):
                return False  # the digits 1..9, each exactly once
            if any(sum(row) != 15 for row in rows) or any(sum(col) != 15 for col in zip(*rows)):
                return False
            return rows[0][0] + rows[2][2] == 10 and rows[0][2] + rows[2][0] == 10  # diagonals (centre 5)

        return sum(is_magic(r, c)
                   for r in range(len(grid) - 2)
                   for c in range(len(grid[0]) - 2))

class Solution:
    def specialGrid(self, n: int) -> List[List[int]]:
        size = 1 << n
        grid = [[0] * size for _ in range(size)]

        def fill(r: int, c: int, size: int, start: int) -> None:
            """Fill the size x size square at (r, c) with start, start + 1, ... in the special order."""
            if size == 1:
                grid[r][c] = start
                return
            h = size // 2
            block = h * h  # numbers per quadrant
            fill(r, c + h, h, start)  # top-right gets the smallest numbers
            fill(r + h, c + h, h, start + block)  # then bottom-right
            fill(r + h, c, h, start + 2 * block)  # then bottom-left
            fill(r, c, h, start + 3 * block)  # top-left gets the largest

        fill(0, 0, size, 0)
        return grid

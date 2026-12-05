class Solution:
    def regionsBySlashes(self, grid: List[str]) -> int:
        n = len(grid)
        size = 3 * n
        wall = [[False] * size for _ in range(size)]
        for r in range(n):
            for c in range(n):
                for k in range(3):
                    if grid[r][c] == "/":
                        wall[3 * r + k][3 * c + 2 - k] = True  # anti-diagonal of the 3 x 3 block
                    elif grid[r][c] == "\\":
                        wall[3 * r + k][3 * c + k] = True  # main diagonal
        regions = 0
        for r in range(size):
            for c in range(size):
                if wall[r][c]:
                    continue
                regions += 1
                wall[r][c] = True  # visited pixels are turned into walls
                stack = [(r, c)]
                while stack:
                    y, x = stack.pop()
                    for ny, nx in ((y + 1, x), (y - 1, x), (y, x + 1), (y, x - 1)):
                        if 0 <= ny < size and 0 <= nx < size and not wall[ny][nx]:
                            wall[ny][nx] = True
                            stack.append((ny, nx))
        return regions

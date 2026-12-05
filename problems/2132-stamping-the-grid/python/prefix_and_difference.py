class Solution:
    def possibleToStamp(self, grid: List[List[int]], stampHeight: int, stampWidth: int) -> bool:
        m, n = len(grid), len(grid[0])
        filled = [[0] * (n + 1) for _ in range(m + 1)]  # prefix sums of occupied cells
        for r in range(m):
            for c in range(n):
                filled[r + 1][c + 1] = filled[r][c + 1] + filled[r + 1][c] - filled[r][c] + grid[r][c]
        diff = [[0] * (n + 1) for _ in range(m + 1)]  # where stamps start and stop
        for r in range(m - stampHeight + 1):
            for c in range(n - stampWidth + 1):
                r2, c2 = r + stampHeight, c + stampWidth
                if filled[r2][c2] - filled[r][c2] - filled[r2][c] + filled[r][c] == 0:  # all empty: stamp here
                    diff[r][c] += 1
                    diff[r][c2] -= 1
                    diff[r2][c] -= 1
                    diff[r2][c2] += 1
        cover = [[0] * (n + 1) for _ in range(m + 1)]  # how many stamps cover each cell
        for r in range(m):
            for c in range(n):
                cover[r + 1][c + 1] = cover[r][c + 1] + cover[r + 1][c] - cover[r][c] + diff[r][c]
                if grid[r][c] == 0 and cover[r + 1][c + 1] == 0:
                    return False  # an empty cell no stamp can reach
        return True

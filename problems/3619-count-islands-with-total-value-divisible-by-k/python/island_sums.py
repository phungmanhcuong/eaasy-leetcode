class Solution:
    def countIslands(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        seen = [[False] * n for _ in range(m)]
        count = 0
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0 or seen[i][j]:
                    continue
                seen[i][j] = True
                stack, total = [(i, j)], 0
                while stack:  # flood-fill one island
                    a, b = stack.pop()
                    total += grid[a][b]
                    for x, y in ((a + 1, b), (a - 1, b), (a, b + 1), (a, b - 1)):
                        if 0 <= x < m and 0 <= y < n and grid[x][y] > 0 and not seen[x][y]:
                            seen[x][y] = True
                            stack.append((x, y))
                count += total % k == 0
        return count

class Solution:
    def largestIsland(self, grid: List[List[int]]) -> int:
        n = len(grid)
        label = [[0] * n for _ in range(n)]  # 0 = water or not labelled yet; islands are numbered from 1
        size = [0]  # size[0]: "island 0" is water
        for r in range(n):
            for c in range(n):
                if grid[r][c] == 1 and label[r][c] == 0:
                    current = len(size)
                    count = 0
                    stack = [(r, c)]
                    label[r][c] = current
                    while stack:
                        cr, cc = stack.pop()
                        count += 1
                        for nr, nc in ((cr + 1, cc), (cr - 1, cc), (cr, cc + 1), (cr, cc - 1)):
                            if 0 <= nr < n and 0 <= nc < n and grid[nr][nc] == 1 and label[nr][nc] == 0:
                                label[nr][nc] = current
                                stack.append((nr, nc))
                    size.append(count)
        best = max(size)  # also covers a grid without water
        for r in range(n):
            for c in range(n):
                if grid[r][c] == 0:
                    # distinct islands touching this water cell
                    around = {label[nr][nc]
                              for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1))
                              if 0 <= nr < n and 0 <= nc < n}
                    best = max(best, 1 + sum(size[i] for i in around))
        return best

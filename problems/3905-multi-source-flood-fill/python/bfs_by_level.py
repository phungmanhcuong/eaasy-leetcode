class Solution:
    def colorGrid(self, n: int, m: int, sources: List[List[int]]) -> List[List[int]]:
        grid = [[0] * m for _ in range(n)]
        level = []
        for r, c, color in sources:
            grid[r][c] = color
            level.append((r, c))
        while level:
            incoming = {}  # uncoloured cell -> largest colour reaching it this level
            for r, c in level:
                color = grid[r][c]
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < n and 0 <= nc < m and grid[nr][nc] == 0:
                        incoming[(nr, nc)] = max(incoming.get((nr, nc), 0), color)
            for (r, c), color in incoming.items():
                grid[r][c] = color  # colour only after the whole level
            level = list(incoming)
        return grid

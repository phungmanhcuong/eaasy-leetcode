class Solution:
    def colorBorder(self, grid: List[List[int]], row: int, col: int, color: int) -> List[List[int]]:
        rows, cols = len(grid), len(grid[0])
        original = grid[row][col]
        component = {(row, col)}
        border = []
        stack = [(row, col)]
        while stack:
            r, c = stack.pop()
            on_border = False
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if not (0 <= nr < rows and 0 <= nc < cols) or grid[nr][nc] != original:
                    on_border = True  # the grid edge, or a neighbour of another colour
                elif (nr, nc) not in component:
                    component.add((nr, nc))
                    stack.append((nr, nc))
            if on_border:
                border.append((r, c))
        res = [line[:] for line in grid]
        for r, c in border:
            res[r][c] = color  # recolour only after the whole component has been examined
        return res

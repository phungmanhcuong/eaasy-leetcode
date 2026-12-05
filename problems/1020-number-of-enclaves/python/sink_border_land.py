class Solution:
    def numEnclaves(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        # land on the border: the starting points of the fill
        stack = [
            (r, c)
            for r in range(rows)
            for c in range(cols)
            if grid[r][c] and (r in (0, rows - 1) or c in (0, cols - 1))
        ]
        reached = set(stack)  # land from which the border can be reached
        while stack:
            r, c = stack.pop()
            for cell in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= cell[0] < rows and 0 <= cell[1] < cols and grid[cell[0]][cell[1]] and cell not in reached:
                    reached.add(cell)
                    stack.append(cell)
        return sum(map(sum, grid)) - len(reached)  # all land minus the land connected to the border

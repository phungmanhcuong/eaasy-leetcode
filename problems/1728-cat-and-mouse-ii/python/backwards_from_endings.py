class Solution:
    def canMouseWin(self, grid: List[str], catJump: int, mouseJump: int) -> bool:
        rows, cols = len(grid), len(grid[0])
        open_cells = [(r, c) for r in range(rows) for c in range(cols) if grid[r][c] != "#"]
        where = {ch: (r, c) for r, c in open_cells for ch in grid[r][c] if ch in "MCF"}

        def moves(jump):
            """For every open cell, the cells reachable in one jump (including staying put)."""
            res = {}
            for r, c in open_cells:
                reach = [(r, c)]  # staying is allowed
                for dr, dc in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                    for step in range(1, jump + 1):
                        y, x = r + dr * step, c + dc * step
                        if not (0 <= y < rows and 0 <= x < cols) or grid[y][x] == "#":
                            break  # cannot jump over a wall
                        reach.append((y, x))
                res[r, c] = reach
            return res

        mouse_moves, cat_moves = moves(mouseJump), moves(catJump)
        food = where["F"]
        MOUSE, CAT = 1, 2
        result = {}  # (mouse cell, cat cell, turn) -> winner; turn 0 = mouse to move
        left = {}  # moves not yet known to lose
        queue = deque()
        for m in open_cells:
            for c in open_cells:
                left[m, c, 0] = len(mouse_moves[m])
                left[m, c, 1] = len(cat_moves[c])
                end = CAT if m == c or c == food else MOUSE if m == food else 0  # finished games
                if end:
                    for t in (0, 1):
                        result[m, c, t] = end
                        queue.append((m, c, t))
        while queue:
            m, c, t = queue.popleft()
            r = result[m, c, t]
            if t == 0:  # the cat moved last: earlier positions are (m, c', cat to move)
                for pc in cat_moves[c]:
                    key = (m, pc, 1)
                    if key in result:
                        continue
                    left[key] -= 1
                    if r == CAT or left[key] == 0:  # a winning move, or no escape
                        result[key] = r
                        queue.append(key)
            else:  # the mouse moved last: earlier positions are (m', c, mouse to move)
                for pm in mouse_moves[m]:
                    key = (pm, c, 0)
                    if key in result:
                        continue
                    left[key] -= 1
                    if r == MOUSE or left[key] == 0:
                        result[key] = r
                        queue.append(key)
        return result.get((where["M"], where["C"], 0)) == MOUSE  # undecided: endless play, the cat wins

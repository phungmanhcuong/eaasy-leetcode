class Solution:
    def minMoves(self, sx: int, sy: int, tx: int, ty: int) -> int:
        def back(x: int, y: int) -> float:
            """Fewest moves from the start to (x, y), by undoing the last move."""
            if (x, y) == (sx, sy):
                return 0
            if x < sx or y < sy or (x == 0 and y == 0):
                return inf  # went below the start, or stuck at (0, 0)
            if x == y:  # the last move came from (0, y) or (x, 0)
                return 1 + min(back(0, y), back(x, 0))
            if x > y:  # the last move changed x
                if x >= 2 * y:
                    return 1 + back(x // 2, y) if x % 2 == 0 else inf  # x was the max: x doubled
                return 1 + back(x - y, y)  # y was the max: y was added
            if y >= 2 * x:
                return 1 + back(x, y // 2) if y % 2 == 0 else inf
            return 1 + back(x, y - x)

        r = back(tx, ty)
        return -1 if r == inf else r

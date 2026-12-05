class Solution:
    def cherryPickup(self, grid: List[List[int]]) -> int:
        rows, cols = len(grid), len(grid[0])
        # best[(a, b)]: most cherries with robot 1 at column a and robot 2 at column b
        best = {(0, cols - 1): grid[0][0] + (grid[0][cols - 1] if cols > 1 else 0)}
        for r in range(1, rows):
            nxt = {}
            for (a, b), value in best.items():
                for na in (a - 1, a, a + 1):
                    for nb in (b - 1, b, b + 1):
                        if 0 <= na < cols and 0 <= nb < cols:
                            gain = grid[r][na] + (0 if na == nb else grid[r][nb])  # a shared cell counts once
                            if value + gain > nxt.get((na, nb), -1):
                                nxt[na, nb] = value + gain
            best = nxt
        return max(best.values())

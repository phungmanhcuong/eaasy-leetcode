class Solution:
    def hasValidPath(self, grid: List[List[str]]) -> bool:
        m, n = len(grid), len(grid[0])
        if (m + n - 1) % 2 or grid[0][0] == ")" or grid[-1][-1] == "(":
            return False  # an odd length or a wrong first/last bracket can never balance
        can = [[set() for _ in range(n)] for _ in range(m)]  # balances some path can have here
        can[0][0] = {1}
        for r in range(m):
            for c in range(n):
                if r == 0 and c == 0:
                    continue
                step = 1 if grid[r][c] == "(" else -1
                before = (can[r - 1][c] if r else set()) | (can[r][c - 1] if c else set())
                can[r][c] = {b + step for b in before if b + step >= 0}  # never below 0
        return 0 in can[-1][-1]

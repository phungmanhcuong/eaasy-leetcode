class Solution:
    def canMakeSquare(self, grid: List[List[str]]) -> bool:
        for r in range(2):
            for c in range(2):  # the 2x2 square with top-left (r, c)
                black = sum(grid[i][j] == "B" for i in (r, r + 1) for j in (c, c + 1))
                if black != 2:
                    return True  # 3 or 4 of one colour: at most one change needed
        return False

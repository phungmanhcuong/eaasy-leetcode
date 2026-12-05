class Solution:
    def findBall(self, grid: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        res = []
        for col in range(n):
            for row in grid:
                d = row[col]  # 1: board slopes right, -1: slopes left
                nxt = col + d
                if nxt < 0 or nxt >= n or row[nxt] != d:
                    col = -1  # hits a wall, or the neighbour slopes the other way (a V)
                    break
                col = nxt
            res.append(col)
        return res

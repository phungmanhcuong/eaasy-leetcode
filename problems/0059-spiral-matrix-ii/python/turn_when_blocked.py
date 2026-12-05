class Solution:
    def generateMatrix(self, n: int) -> List[List[int]]:
        res = [[0] * n for _ in range(n)]  # 0 means "not filled yet"
        dirs = [(0, 1), (1, 0), (0, -1), (-1, 0)]  # right, down, left, up
        r = c = d = 0
        for value in range(1, n * n + 1):
            res[r][c] = value
            nr, nc = r + dirs[d][0], c + dirs[d][1]
            if not (0 <= nr < n and 0 <= nc < n) or res[nr][nc]:
                d = (d + 1) % 4  # a wall or a filled cell ahead: turn right
                nr, nc = r + dirs[d][0], c + dirs[d][1]
            r, c = nr, nc
        return res

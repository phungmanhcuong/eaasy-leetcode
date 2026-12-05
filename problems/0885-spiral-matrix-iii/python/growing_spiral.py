class Solution:
    def spiralMatrixIII(self, rows: int, cols: int, rStart: int, cStart: int) -> List[List[int]]:
        res = [[rStart, cStart]]
        dirs = ((0, 1), (1, 0), (0, -1), (-1, 0))  # east, south, west, north
        r, c, d = rStart, cStart, 0
        side = 1
        while len(res) < rows * cols:
            for _ in range(2):  # side lengths 1, 1, 2, 2, 3, 3, ...
                dr, dc = dirs[d]
                for _ in range(side):
                    r += dr
                    c += dc
                    if 0 <= r < rows and 0 <= c < cols:
                        res.append([r, c])  # outside the grid the walk goes on, nothing is recorded
                d = (d + 1) % 4
            side += 1
        return res

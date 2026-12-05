class Solution:
    def maximalRectangle(self, matrix: List[List[str]]) -> int:
        m, n = len(matrix), len(matrix[0])
        width = [[0] * n for _ in range(m)]  # width[r][c]: consecutive 1s ending at (r, c), going left
        best = 0
        for r in range(m):
            for c in range(n):
                if matrix[r][c] == "0":
                    continue
                width[r][c] = width[r][c - 1] + 1 if c else 1
                # rectangles whose bottom-right corner is (r, c): grow upwards, the width can only shrink
                w = width[r][c]
                top = r
                while top >= 0 and width[top][c]:
                    w = min(w, width[top][c])
                    best = max(best, w * (r - top + 1))
                    top -= 1
        return best

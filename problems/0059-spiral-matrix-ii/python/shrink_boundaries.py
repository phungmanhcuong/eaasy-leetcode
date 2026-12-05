class Solution:
    def generateMatrix(self, n: int) -> List[List[int]]:
        res = [[0] * n for _ in range(n)]
        top, bottom, left, right = 0, n - 1, 0, n - 1
        nxt = 1
        while top <= bottom:  # square: rows and columns run out together
            for c in range(left, right + 1):
                res[top][c] = nxt
                nxt += 1
            top += 1
            for r in range(top, bottom + 1):
                res[r][right] = nxt
                nxt += 1
            right -= 1
            for c in range(right, left - 1, -1):
                res[bottom][c] = nxt
                nxt += 1
            bottom -= 1
            for r in range(bottom, top - 1, -1):
                res[r][left] = nxt
                nxt += 1
            left += 1
        return res

class Solution:
    def countSquares(self, matrix: List[List[int]]) -> int:
        m, n = len(matrix), len(matrix[0])
        size = [[0] * n for _ in range(m)]  # largest all-ones square with (r, c) as its bottom-right corner
        total = 0
        for r in range(m):
            for c in range(n):
                if matrix[r][c]:
                    if r == 0 or c == 0:
                        size[r][c] = 1
                    else:
                        size[r][c] = 1 + min(size[r - 1][c - 1], size[r - 1][c], size[r][c - 1])
                    total += size[r][c]  # squares of side 1 .. size end at this corner
        return total

class Solution:
    def matrixBlockSum(self, mat: List[List[int]], k: int) -> List[List[int]]:
        m, n = len(mat), len(mat[0])
        pre = [[0] * (n + 1) for _ in range(m + 1)]  # pre[r][c]: sum of the rectangle above and left of (r, c)
        for r in range(m):
            for c in range(n):
                pre[r + 1][c + 1] = mat[r][c] + pre[r][c + 1] + pre[r + 1][c] - pre[r][c]
        res = [[0] * n for _ in range(m)]
        for r in range(m):
            for c in range(n):
                r1, c1 = max(0, r - k), max(0, c - k)  # keep the block inside the grid
                r2, c2 = min(m, r + k + 1), min(n, c + k + 1)
                res[r][c] = pre[r2][c2] - pre[r1][c2] - pre[r2][c1] + pre[r1][c1]
        return res

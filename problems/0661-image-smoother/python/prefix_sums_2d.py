class Solution:
    def imageSmoother(self, img: List[List[int]]) -> List[List[int]]:
        m, n = len(img), len(img[0])
        pre = [[0] * (n + 1) for _ in range(m + 1)]  # pre[i][j]: sum of the first i rows and j columns
        for i in range(m):
            for j in range(n):
                pre[i + 1][j + 1] = img[i][j] + pre[i][j + 1] + pre[i + 1][j] - pre[i][j]
        res = [[0] * n for _ in range(m)]
        for r in range(m):
            for c in range(n):
                r1, c1 = max(0, r - 1), max(0, c - 1)
                r2, c2 = min(m, r + 2), min(n, c + 2)  # exclusive
                total = pre[r2][c2] - pre[r1][c2] - pre[r2][c1] + pre[r1][c1]
                res[r][c] = total // ((r2 - r1) * (c2 - c1))
        return res

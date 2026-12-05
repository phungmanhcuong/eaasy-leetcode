class Solution:
    def maxSideLength(self, mat: List[List[int]], threshold: int) -> int:
        m, n = len(mat), len(mat[0])
        pre = [[0] * (n + 1) for _ in range(m + 1)]  # pre[r][c]: sum of the rectangle above and left of (r, c)
        best = 0
        for r in range(1, m + 1):
            for c in range(1, n + 1):
                pre[r][c] = mat[r - 1][c - 1] + pre[r - 1][c] + pre[r][c - 1] - pre[r - 1][c - 1]
                k = best + 1  # only a square larger than the best can improve the answer
                if r >= k and c >= k:
                    if pre[r][c] - pre[r - k][c] - pre[r][c - k] + pre[r - k][c - k] <= threshold:
                        best = k
        return best

class Solution:
    def updateMatrix(self, mat: List[List[int]]) -> List[List[int]]:
        m, n = len(mat), len(mat[0])
        far = m + n  # larger than any real distance
        dist = [[0] * n for _ in range(m)]
        for r in range(m):  # pass 1: the nearest zero reached by moving only down and right
            for c in range(n):
                if mat[r][c]:
                    up = dist[r - 1][c] if r > 0 else far
                    left = dist[r][c - 1] if c > 0 else far
                    dist[r][c] = min(up, left) + 1
        for r in range(m - 1, -1, -1):  # pass 2: also allow coming from below and from the right
            for c in range(n - 1, -1, -1):
                if mat[r][c]:
                    down = dist[r + 1][c] if r + 1 < m else far
                    right = dist[r][c + 1] if c + 1 < n else far
                    dist[r][c] = min(dist[r][c], down + 1, right + 1)
        return dist

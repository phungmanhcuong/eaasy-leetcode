class Solution:
    def updateMatrix(self, mat: List[List[int]]) -> List[List[int]]:
        m, n = len(mat), len(mat[0])
        dist = [[0 if mat[r][c] == 0 else -1 for c in range(n)] for r in range(m)]  # -1: not reached yet
        queue = deque((r, c) for r in range(m) for c in range(n) if mat[r][c] == 0)  # every zero is a source
        while queue:
            r, c = queue.popleft()
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n and dist[nr][nc] == -1:
                    dist[nr][nc] = dist[r][c] + 1  # first time reached: the shortest distance
                    queue.append((nr, nc))
        return dist

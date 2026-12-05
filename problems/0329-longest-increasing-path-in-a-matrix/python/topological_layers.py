class Solution:
    def longestIncreasingPath(self, matrix: List[List[int]]) -> int:
        m, n = len(matrix), len(matrix[0])

        def neighbours(r: int, c: int):
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n:
                    yield nr, nc

        # number of strictly smaller neighbours (incoming edges)
        smaller = [[sum(matrix[nr][nc] < matrix[r][c] for nr, nc in neighbours(r, c)) for c in range(n)]
                   for r in range(m)]
        level = [(r, c) for r in range(m) for c in range(n) if smaller[r][c] == 0]  # the local minima
        layers = 0
        while level:
            layers += 1
            nxt = []
            for r, c in level:
                for nr, nc in neighbours(r, c):
                    if matrix[nr][nc] > matrix[r][c]:
                        smaller[nr][nc] -= 1
                        if smaller[nr][nc] == 0:
                            nxt.append((nr, nc))  # all its smaller neighbours are done
            level = nxt
        return layers

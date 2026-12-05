class Solution:
    def minMoves(self, matrix: List[str]) -> int:
        m, n = len(matrix), len(matrix[0])
        portals = defaultdict(list)
        for i, row in enumerate(matrix):
            for j, ch in enumerate(row):
                if ch.isupper():
                    portals[ch].append((i, j))
        dist = [[inf] * n for _ in range(m)]
        dist[0][0] = 0
        used = set()  # each letter's portal works once
        dq = deque([(0, 0)])
        while dq:
            i, j = dq.popleft()
            d = dist[i][j]
            if (i, j) == (m - 1, n - 1):
                return d
            ch = matrix[i][j]
            if ch.isupper() and ch not in used:
                used.add(ch)
                for a, b in portals[ch]:
                    if dist[a][b] > d:
                        dist[a][b] = d  # free move: front of the deque
                        dq.appendleft((a, b))
            for a, b in ((i + 1, j), (i - 1, j), (i, j + 1), (i, j - 1)):
                if 0 <= a < m and 0 <= b < n and matrix[a][b] != "#" and dist[a][b] > d + 1:
                    dist[a][b] = d + 1  # normal step: back of the deque
                    dq.append((a, b))
        return -1

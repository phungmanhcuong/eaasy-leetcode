class Solution:
    def minFlips(self, mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])
        start = sum(1 << (r * n + c) for r in range(m) for c in range(n) if mat[r][c])
        moves = []  # the bits one press flips
        for r in range(m):
            for c in range(n):
                bits = 0
                for nr, nc in ((r, c), (r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n:
                        bits |= 1 << (nr * n + nc)
                moves.append(bits)
        dist = {start: 0}
        queue = deque([start])
        while queue:
            state = queue.popleft()
            if state == 0:
                return dist[state]
            for move in moves:
                nxt = state ^ move
                if nxt not in dist:
                    dist[nxt] = dist[state] + 1
                    queue.append(nxt)
        return -1

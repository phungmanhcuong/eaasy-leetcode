class Solution:
    def maxMoves(self, kx: int, ky: int, positions: List[List[int]]) -> int:
        p = len(positions)
        pts = [tuple(x) for x in positions] + [(kx, ky)]  # point p is the knight's start

        def bfs(sx: int, sy: int) -> List[List[int]]:
            d = [[-1] * 50 for _ in range(50)]
            d[sx][sy] = 0
            queue = deque([(sx, sy)])
            while queue:
                x, y = queue.popleft()
                for dx, dy in ((1, 2), (2, 1), (-1, 2), (-2, 1), (1, -2), (2, -1), (-1, -2), (-2, -1)):
                    nx, ny = x + dx, y + dy
                    if 0 <= nx < 50 and 0 <= ny < 50 and d[nx][ny] == -1:
                        d[nx][ny] = d[x][y] + 1
                        queue.append((nx, ny))
            return d

        dist = []
        for sx, sy in pts:
            d = bfs(sx, sy)
            dist.append([d[x][y] for x, y in pts])  # knight moves between every pair of points

        @cache
        def play(left: int, at: int) -> int:
            """Total moves from here when the pawns in `left` remain and the knight stands on point `at`."""
            if left == 0:
                return 0
            alice = (p - bin(left).count("1")) % 2 == 0  # Alice moves when an even number of pawns is gone
            options = [dist[at][i] + play(left & ~(1 << i), i) for i in range(p) if left >> i & 1]
            return max(options) if alice else min(options)

        return play((1 << p) - 1, p)

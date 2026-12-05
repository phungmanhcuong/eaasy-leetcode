class Solution:
    def minPushBox(self, grid: List[List[str]]) -> int:
        m, n = len(grid), len(grid[0])
        for r in range(m):
            for c in range(n):
                if grid[r][c] == "B":
                    box = (r, c)
                elif grid[r][c] == "S":
                    player = (r, c)
                elif grid[r][c] == "T":
                    target = (r, c)

        def free(r: int, c: int) -> bool:
            return 0 <= r < m and 0 <= c < n and grid[r][c] != "#"

        best = {(box, player): 0}  # (box, player) -> fewest pushes
        deque_ = deque([(0, box, player)])
        while deque_:
            d, b, p = deque_.popleft()
            if d > best[b, p]:
                continue  # an outdated entry
            if b == target:
                return d
            for dr, dc in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                np_ = (p[0] + dr, p[1] + dc)
                if not free(*np_):
                    continue
                if np_ == b:  # the player steps into the box: it is pushed one cell further
                    nb = (b[0] + dr, b[1] + dc)
                    if free(*nb) and d + 1 < best.get((nb, np_), inf):
                        best[nb, np_] = d + 1
                        deque_.append((d + 1, nb, np_))  # a push costs 1
                elif d < best.get((b, np_), inf):
                    best[b, np_] = d
                    deque_.appendleft((d, b, np_))  # walking is free
        return -1

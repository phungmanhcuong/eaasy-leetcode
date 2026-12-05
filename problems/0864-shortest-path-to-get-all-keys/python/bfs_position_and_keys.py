class Solution:
    def shortestPathAllKeys(self, grid: List[str]) -> int:
        m, n = len(grid), len(grid[0])
        all_keys = 0  # bitmask of every key in the grid
        start = None
        for r, row in enumerate(grid):
            for c, ch in enumerate(row):
                if ch == "@":
                    start = (r, c)
                elif ch.islower():
                    all_keys |= 1 << (ord(ch) - ord("a"))
        seen = {(start[0], start[1], 0)}
        queue = deque([(start[0], start[1], 0, 0)])  # (row, column, keys, steps)
        while queue:
            r, c, keys, steps = queue.popleft()
            if keys == all_keys:
                return steps
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if not (0 <= nr < m and 0 <= nc < n):
                    continue
                ch = grid[nr][nc]
                if ch == "#":
                    continue
                if ch.isupper() and not keys >> (ord(ch) - ord("A")) & 1:
                    continue  # a lock without its key
                nkeys = keys | 1 << (ord(ch) - ord("a")) if ch.islower() else keys  # pick the key up
                if (nr, nc, nkeys) not in seen:
                    seen.add((nr, nc, nkeys))
                    queue.append((nr, nc, nkeys, steps + 1))
        return -1

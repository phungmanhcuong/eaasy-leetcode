class Solution:
    def minimumVisitedCells(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        row_next = [list(range(n + 1)) for _ in range(m)]  # first unvisited column >= c in each row
        col_next = [list(range(m + 1)) for _ in range(n)]  # first unvisited row >= r in each column

        def find(nxt: List[int], x: int) -> int:
            root = x
            while nxt[root] != root:
                root = nxt[root]
            while nxt[x] != root:  # shorten the path for later searches
                nxt[x], x = root, nxt[x]
            return root

        dist = {(0, 0): 1}  # cells visited so far, the start included
        row_next[0][0] = 1
        col_next[0][0] = 1
        queue = deque([(0, 0)])
        while queue:
            r, c = queue.popleft()
            if (r, c) == (m - 1, n - 1):
                return dist[(r, c)]
            reach = grid[r][c]
            targets = []
            k = find(row_next[r], c + 1)
            while k <= min(n - 1, c + reach):
                targets.append((r, k))
                row_next[r][k] = k + 1
                k = find(row_next[r], k + 1)
            k = find(col_next[c], r + 1)
            while k <= min(m - 1, r + reach):
                targets.append((k, c))
                col_next[c][k] = k + 1
                k = find(col_next[c], k + 1)
            for nr, nc in targets:
                if (nr, nc) not in dist:
                    dist[(nr, nc)] = dist[(r, c)] + 1
                    row_next[nr][nc] = nc + 1  # skip this cell from now on, in its row...
                    col_next[nc][nr] = nr + 1  # ...and in its column
                    queue.append((nr, nc))
        return -1

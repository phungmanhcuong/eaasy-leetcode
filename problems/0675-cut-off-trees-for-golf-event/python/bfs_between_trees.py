class Solution:
    def cutOffTree(self, forest: List[List[int]]) -> int:
        m, n = len(forest), len(forest[0])

        def distance(sr: int, sc: int, tr: int, tc: int) -> int:
            """Fewest steps between two cells through non-zero cells; -1 if unreachable."""
            seen = [[False] * n for _ in range(m)]
            seen[sr][sc] = True
            queue = deque([(sr, sc, 0)])
            while queue:
                r, c, steps = queue.popleft()
                if r == tr and c == tc:
                    return steps
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n and not seen[nr][nc] and forest[nr][nc] != 0:
                        seen[nr][nc] = True
                        queue.append((nr, nc, steps + 1))
            return -1

        # the order of cutting is forced: by increasing height
        trees = sorted((h, r, c) for r, row in enumerate(forest) for c, h in enumerate(row) if h > 1)
        total = 0
        r = c = 0
        for _, tr, tc in trees:
            steps = distance(r, c, tr, tc)
            if steps < 0:
                return -1
            total += steps
            r, c = tr, tc
        return total

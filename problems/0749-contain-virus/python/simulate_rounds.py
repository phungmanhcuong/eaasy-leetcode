class Solution:
    def containVirus(self, isInfected: List[List[int]]) -> int:
        grid = [row[:] for row in isInfected]  # 0 healthy, 1 infected and active, -1 infected and walled off
        m, n = len(grid), len(grid[0])
        walls = 0
        while True:
            seen = set()
            regions = []  # (cells, frontier, walls needed) of each active region
            for r in range(m):
                for c in range(n):
                    if grid[r][c] != 1 or (r, c) in seen:
                        continue
                    cells, frontier, needed = [], set(), 0
                    stack = [(r, c)]
                    seen.add((r, c))
                    while stack:
                        cr, cc = stack.pop()
                        cells.append((cr, cc))
                        for nr, nc in ((cr + 1, cc), (cr - 1, cc), (cr, cc + 1), (cr, cc - 1)):
                            if not (0 <= nr < m and 0 <= nc < n):
                                continue
                            if grid[nr][nc] == 0:
                                frontier.add((nr, nc))  # a threatened cell is counted once ...
                                needed += 1  # ... but every shared side needs its own wall
                            elif grid[nr][nc] == 1 and (nr, nc) not in seen:
                                seen.add((nr, nc))
                                stack.append((nr, nc))
                    regions.append((cells, frontier, needed))
            if not regions:
                return walls
            worst = max(range(len(regions)), key=lambda i: len(regions[i][1]))
            if not regions[worst][1]:
                return walls  # no active region can spread any more
            walls += regions[worst][2]
            for r, c in regions[worst][0]:
                grid[r][c] = -1  # quarantined for good
            for i, (_, frontier, _) in enumerate(regions):
                if i != worst:
                    for r, c in frontier:
                        grid[r][c] = 1  # the other regions spread overnight

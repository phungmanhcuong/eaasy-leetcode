class Solution:
    def maxPoints(self, grid: List[List[int]], queries: List[int]) -> List[int]:
        m, n = len(grid), len(grid[0])
        border = [(grid[0][0], 0, 0)]  # (value, row, col)
        seen = {(0, 0)}
        taken = 0
        res = [0] * len(queries)
        for qi in sorted(range(len(queries)), key=lambda i: queries[i]):  # small queries first
            while border and border[0][0] < queries[qi]:
                _, r, c = heapq.heappop(border)  # this cell scores for this query and every bigger one
                taken += 1
                for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                    if 0 <= nr < m and 0 <= nc < n and (nr, nc) not in seen:
                        seen.add((nr, nc))
                        heapq.heappush(border, (grid[nr][nc], nr, nc))
            res[qi] = taken
        return res

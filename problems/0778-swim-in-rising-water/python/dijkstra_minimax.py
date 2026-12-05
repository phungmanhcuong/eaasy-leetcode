class Solution:
    def swimInWater(self, grid: List[List[int]]) -> int:
        n = len(grid)
        seen = {(0, 0)}
        heap = [(grid[0][0], 0, 0)]  # (height, row, column): the lowest cell on the frontier first
        time = 0  # the highest cell entered so far
        while heap:
            height, r, c = heappop(heap)
            time = max(time, height)
            if r == c == n - 1:
                return time
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < n and 0 <= nc < n and (nr, nc) not in seen:
                    seen.add((nr, nc))
                    heappush(heap, (grid[nr][nc], nr, nc))
        return -1

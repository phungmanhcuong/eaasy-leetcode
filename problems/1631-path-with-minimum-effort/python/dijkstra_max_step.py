class Solution:
    def minimumEffortPath(self, heights: List[List[int]]) -> int:
        m, n = len(heights), len(heights[0])
        effort = [[inf] * n for _ in range(m)]  # the smallest "largest step" of any path found to each cell
        effort[0][0] = 0
        heap = [(0, 0, 0)]
        while heap:
            e, r, c = heapq.heappop(heap)
            if e > effort[r][c]:
                continue  # an old, worse entry
            if (r, c) == (m - 1, n - 1):
                return e  # final: every other path is at least this hard
            for y, x in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= y < m and 0 <= x < n:
                    nxt = max(e, abs(heights[y][x] - heights[r][c]))  # the path's largest step
                    if nxt < effort[y][x]:
                        effort[y][x] = nxt
                        heapq.heappush(heap, (nxt, y, x))
        return 0

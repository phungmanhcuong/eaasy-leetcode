class Solution:
    def maximumSafenessFactor(self, grid: List[List[int]]) -> int:
        n = len(grid)
        dist = [[-1] * n for _ in range(n)]  # steps to the nearest thief
        queue = deque()
        for r in range(n):
            for c in range(n):
                if grid[r][c] == 1:
                    dist[r][c] = 0
                    queue.append((r, c))  # all thieves start together
        while queue:
            r, c = queue.popleft()
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < n and 0 <= nc < n and dist[nr][nc] == -1:
                    dist[nr][nc] = dist[r][c] + 1
                    queue.append((nr, nc))
        # grow the path from the safest reachable cell first; the answer is the smallest value on the way
        heap = [(-dist[0][0], 0, 0)]
        seen = {(0, 0)}
        while heap:
            neg, r, c = heapq.heappop(heap)
            if (r, c) == (n - 1, n - 1):
                return -neg
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < n and 0 <= nc < n and (nr, nc) not in seen:
                    seen.add((nr, nc))
                    heapq.heappush(heap, (-min(-neg, dist[nr][nc]), nr, nc))
        return 0

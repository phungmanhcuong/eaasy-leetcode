class Solution:
    def trapRainWater(self, heightMap: List[List[int]]) -> int:
        m, n = len(heightMap), len(heightMap[0])
        seen = [[False] * n for _ in range(m)]
        heap = []  # (level, row, col): cells on the current boundary with the water level that holds there
        for r in range(m):
            for c in range(n):
                if r in (0, m - 1) or c in (0, n - 1):
                    heap.append((heightMap[r][c], r, c))  # the outer border holds no water
                    seen[r][c] = True
        heapify(heap)
        water = 0
        while heap:
            level, r, c = heappop(heap)  # the lowest point of the boundary: water inside cannot stand higher
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n and not seen[nr][nc]:
                    seen[nr][nc] = True
                    h = heightMap[nr][nc]
                    if h < level:
                        water += level - h  # fill the neighbour up to the boundary level
                    heappush(heap, (max(level, h), nr, nc))  # it joins the boundary
        return water

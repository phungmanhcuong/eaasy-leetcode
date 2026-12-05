class Solution:
    def minCost(self, m: int, n: int, penalty: List[List[int]]) -> int:
        dist = {(0, 0, 1): 1}  # (row, col, 1 if the next action is odd); entering (0, 0) costs 1
        pq = [(1, 0, 0, 1)]
        while pq:
            d, r, c, p = heapq.heappop(pq)
            if d > dist[(r, c, p)]:
                continue
            if r == m - 1 and c == n - 1:
                return d
            moves = [(r, c, penalty[r][c])]  # wait
            for dr, dc, forward in ((0, 1, 1), (1, 0, 1), (0, -1, 0), (-1, 0, 0)):
                nr, nc = r + dr, c + dc
                if 0 <= nr < m and 0 <= nc < n:
                    cost = (nr + 1) * (nc + 1)  # entrance cost
                    if forward != p:
                        cost += penalty[r][c]  # odd actions go right/down, even ones left/up
                    moves.append((nr, nc, cost))
            for nr, nc, cost in moves:
                key = (nr, nc, 1 - p)
                if d + cost < dist.get(key, inf):
                    dist[key] = d + cost
                    heapq.heappush(pq, (d + cost, nr, nc, 1 - p))
        return -1

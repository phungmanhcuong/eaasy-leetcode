class Solution:
    def findTheCity(self, n: int, edges: List[List[int]], distanceThreshold: int) -> int:
        dist = [[inf] * n for _ in range(n)]
        for i in range(n):
            dist[i][i] = 0
        for a, b, w in edges:
            dist[a][b] = dist[b][a] = min(dist[a][b], w)
        for k in range(n):  # allow city k as a stop in between
            dk = dist[k]
            for i in range(n):
                dik = dist[i][k]
                if dik == inf:
                    continue
                row = dist[i]
                for j in range(n):
                    if dik + dk[j] < row[j]:
                        row[j] = dik + dk[j]
        counts = [sum(1 for j in range(n) if j != i and dist[i][j] <= distanceThreshold) for i in range(n)]
        return max(range(n), key=lambda i: (-counts[i], i))  # fewest reachable, larger index on a tie

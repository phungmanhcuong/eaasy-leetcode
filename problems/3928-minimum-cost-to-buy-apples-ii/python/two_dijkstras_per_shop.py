class Solution:
    def minCost(self, n: int, prices: List[int], roads: List[List[int]]) -> List[int]:
        adj = [[] for _ in range(n)]  # (to, cost, cost * tax)
        for u, v, cost, tax in roads:
            adj[u].append((v, cost, cost * tax))
            adj[v].append((u, cost, cost * tax))

        def dijkstra(src: int, field: int) -> List[float]:
            dist = [inf] * n
            dist[src] = 0
            pq = [(0, src)]
            while pq:
                d, x = heapq.heappop(pq)
                if d > dist[x]:
                    continue
                for e in adj[x]:
                    nd = d + e[field]
                    if nd < dist[e[0]]:
                        dist[e[0]] = nd
                        heapq.heappush(pq, (nd, e[0]))
            return dist

        ans = []
        for i in range(n):
            out = dijkstra(i, 1)  # going out empty
            back = dijkstra(i, 2)  # coming back loaded (two-way roads: same as going there)
            ans.append(min(prices[i], min(out[j] + prices[j] + back[j] for j in range(n))))
        return ans

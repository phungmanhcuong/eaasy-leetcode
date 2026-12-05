class Solution:
    def minTimeMaxPower(self, n: int, edges: List[List[int]], power: int, cost: List[int], source: int, target: int) -> List[int]:
        adj = [[] for _ in range(n)]
        for u, v, t in edges:
            adj[u].append((v, t))  # directed
        dist = {(source, power): 0}  # fastest time to be at a node with this much power left
        pq = [(0, -power, source)]  # time, then more power first
        while pq:
            t, neg_p, v = heapq.heappop(pq)
            p = -neg_p
            if t > dist[(v, p)]:
                continue
            if v == target:
                return [t, p]  # fastest, and the most power among the fastest
            if p < cost[v]:
                continue  # not enough power to leave v
            left = p - cost[v]
            for u, w in adj[v]:
                nt = t + w
                if nt < dist.get((u, left), inf):
                    dist[(u, left)] = nt
                    heapq.heappush(pq, (nt, -left, u))
        return [-1, -1]

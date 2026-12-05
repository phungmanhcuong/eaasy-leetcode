class Solution:
    def maxProbability(self, n: int, edges: List[List[int]], succProb: List[float], start_node: int, end_node: int) -> float:
        adj = defaultdict(list)  # node -> (neighbour, probability)
        for (a, b), p in zip(edges, succProb):
            adj[a].append((b, p))
            adj[b].append((a, p))
        best = [0.0] * n
        best[start_node] = 1.0
        heap = [(-1.0, start_node)]  # negative values: Python's heap gives the smallest first
        while heap:
            neg, v = heapq.heappop(heap)
            p = -neg
            if p < best[v]:
                continue  # an old, worse entry
            if v == end_node:
                return p  # final: no later path can be more likely
            for u, q in adj[v]:
                if p * q > best[u]:
                    best[u] = p * q
                    heapq.heappush(heap, (-best[u], u))
        return 0.0

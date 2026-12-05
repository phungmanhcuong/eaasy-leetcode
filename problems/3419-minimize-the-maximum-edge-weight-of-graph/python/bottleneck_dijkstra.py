class Solution:
    def minMaxWeight(self, n: int, edges: List[List[int]], threshold: int) -> int:
        into = defaultdict(list)  # reversed edges: who can reach this node
        for a, b, w in edges:
            into[b].append((a, w))
        cost = [inf] * n  # smallest possible heaviest edge on a path to node 0
        cost[0] = 0
        heap = [(0, 0)]
        while heap:
            c, v = heapq.heappop(heap)
            if c > cost[v]:
                continue
            for u, w in into[v]:
                nc = max(c, w)  # a path costs its heaviest edge
                if nc < cost[u]:
                    cost[u] = nc
                    heapq.heappush(heap, (nc, u))
        worst = max(cost)
        return -1 if worst == inf else worst  # -1: some node cannot reach 0

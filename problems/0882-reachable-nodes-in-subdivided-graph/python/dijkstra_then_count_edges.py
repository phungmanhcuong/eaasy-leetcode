class Solution:
    def reachableNodes(self, edges: List[List[int]], maxMoves: int, n: int) -> int:
        adj = defaultdict(list)
        for u, v, cnt in edges:
            adj[u].append((v, cnt + 1))  # crossing an edge with cnt new nodes costs cnt + 1 moves
            adj[v].append((u, cnt + 1))
        dist = {0: 0}
        heap = [(0, 0)]
        while heap:
            d, u = heappop(heap)
            if d > dist[u]:
                continue
            for v, w in adj[u]:
                nd = d + w
                if nd <= maxMoves and nd < dist.get(v, inf):
                    dist[v] = nd
                    heappush(heap, (nd, v))
        reachable = len(dist)  # the original nodes within maxMoves
        for u, v, cnt in edges:
            from_u = maxMoves - dist[u] if u in dist else 0  # moves left on arriving at u
            from_v = maxMoves - dist[v] if v in dist else 0
            reachable += min(cnt, from_u + from_v)  # covered from both ends, never more than exist
        return reachable

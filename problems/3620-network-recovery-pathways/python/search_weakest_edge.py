class Solution:
    def findMaxPathScore(self, edges: List[List[int]], online: List[bool], k: int) -> int:
        n = len(online)
        out = defaultdict(list)
        indeg = [0] * n
        for u, v, c in edges:
            out[u].append((v, c))
            indeg[v] += 1
        topo = [v for v in range(n) if indeg[v] == 0]  # a topological order of the DAG
        for v in topo:
            for w, _ in out[v]:
                indeg[w] -= 1
                if indeg[w] == 0:
                    topo.append(w)

        def reachable(x: int) -> bool:
            """Cheapest path 0 -> n-1 using only edges costing at least x, through online nodes: at most k?"""
            cost = [inf] * n
            cost[0] = 0
            for v in topo:
                if cost[v] == inf or not online[v]:
                    continue
                for w, c in out[v]:
                    if c >= x and online[w] and cost[v] + c < cost[w]:
                        cost[w] = cost[v] + c
            return cost[n - 1] <= k

        if not reachable(0):
            return -1
        lo, hi = 0, max((c for _, _, c in edges), default=0)
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if reachable(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

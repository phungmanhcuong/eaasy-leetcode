class Solution:
    def maximalPathQuality(self, values: List[int], edges: List[List[int]], maxTime: int) -> int:
        adj = defaultdict(list)
        for a, b, t in edges:
            adj[a].append((b, t))
            adj[b].append((a, t))
        visits = [0] * len(values)  # how many times each node is on the current walk
        visits[0] = 1
        best = 0

        def dfs(v: int, time_left: int, quality: int) -> None:
            nonlocal best
            if v == 0:
                best = max(best, quality)  # a valid walk can end here
            for u, t in adj[v]:
                if t <= time_left:
                    visits[u] += 1
                    dfs(u, time_left - t, quality + (values[u] if visits[u] == 1 else 0))  # a value counts once
                    visits[u] -= 1

        dfs(0, maxTime, values[0])
        return best

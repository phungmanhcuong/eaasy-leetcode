class Solution:
    def shortestDistanceAfterQueries(self, n: int, queries: List[List[int]]) -> List[int]:
        nxt = list(range(1, n + 1))  # next city on the current shortest route; -1 = skipped
        dist = n - 1
        res = []
        for u, v in queries:
            if nxt[u] != -1 and nxt[u] < v:  # u is on the route and the road is a real shortcut
                x = nxt[u]
                while x < v:  # every city strictly between u and v drops off the route
                    after = nxt[x]
                    nxt[x] = -1
                    dist -= 1
                    x = after
                nxt[u] = v
            res.append(dist)
        return res

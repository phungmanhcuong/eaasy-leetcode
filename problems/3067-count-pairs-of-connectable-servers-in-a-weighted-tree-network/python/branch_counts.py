class Solution:
    def countPairsOfConnectableServers(self, edges: List[List[int]], signalSpeed: int) -> List[int]:
        n = len(edges) + 1
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))

        def count_good(start: int, middle: int, dist: int) -> int:
            """Servers in this branch whose distance from the middle is divisible by signalSpeed."""
            good = 0
            stack = [(start, middle, dist)]
            while stack:
                v, parent, d = stack.pop()
                good += d % signalSpeed == 0
                for u, w in adj[v]:
                    if u != parent:
                        stack.append((u, v, d + w))
            return good

        res = [0] * n
        for c in range(n):  # c is the middle server
            before = 0  # good servers in the branches already seen
            for v, w in adj[c]:
                here = count_good(v, c, w)
                res[c] += before * here  # one from an earlier branch, one from this one
                before += here
        return res

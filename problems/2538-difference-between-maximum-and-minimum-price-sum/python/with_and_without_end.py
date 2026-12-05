class Solution:
    def maxOutput(self, n: int, edges: List[List[int]], price: List[int]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent = [-2] * n
        parent[0] = -1
        order = [0]
        for v in order:
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u] = v
                    order.append(u)
        full = [0] * n  # best path going down from v, counting its far end
        cut = [0] * n  # the same, but without the far end's price
        best = 0
        for v in reversed(order):  # children before parents
            a, b = price[v], 0  # v alone: the far end is v itself; without it: nothing
            for c in adj[v]:
                if c == parent[v]:
                    continue
                best = max(best, a + cut[c], b + full[c])  # join two branches at v
                a = max(a, full[c] + price[v])
                b = max(b, cut[c] + price[v])
            full[v], cut[v] = a, b
        return best

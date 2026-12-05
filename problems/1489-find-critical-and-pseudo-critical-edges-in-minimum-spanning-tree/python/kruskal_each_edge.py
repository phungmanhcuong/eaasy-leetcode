class Solution:
    def findCriticalAndPseudoCriticalEdges(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        order = sorted(range(len(edges)), key=lambda e: edges[e][2])  # lightest edges first

        def mst_weight(banned: int = -1, forced: int = -1) -> float:
            """Kruskal's algorithm, skipping edge `banned` and starting with edge `forced`."""
            parent = list(range(n))

            def find(x: int) -> int:
                while parent[x] != x:
                    parent[x] = parent[parent[x]]
                    x = parent[x]
                return x

            weight = joined = 0
            if forced >= 0:
                a, b, w = edges[forced]
                parent[find(a)] = find(b)
                weight, joined = w, 1
            for e in order:
                if e == banned:
                    continue
                a, b, w = edges[e]
                ra, rb = find(a), find(b)
                if ra != rb:  # joins two separate parts: use it
                    parent[ra] = rb
                    weight += w
                    joined += 1
            return weight if joined == n - 1 else inf  # not connected: "infinitely" expensive

        best = mst_weight()
        critical, pseudo = [], []
        for e in range(len(edges)):
            if mst_weight(banned=e) > best:
                critical.append(e)  # without it the tree costs more (or cannot be built)
            elif mst_weight(forced=e) == best:
                pseudo.append(e)  # some cheapest tree uses it, but not every one
        return [critical, pseudo]

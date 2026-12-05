class Solution:
    def maxStability(self, n: int, edges: List[List[int]], k: int) -> int:
        def build(x: int):
            """Spanning tree with every edge at least x: (works?, upgrades used); x = None skips strength checks."""
            parent = list(range(n))

            def find(v: int) -> int:
                while parent[v] != v:
                    parent[v] = parent[parent[v]]
                    v = parent[v]
                return v

            def union(a: int, b: int) -> bool:
                ra, rb = find(a), find(b)
                if ra == rb:
                    return False
                parent[ra] = rb
                return True

            parts, used = n, 0
            for a, b, s, must in edges:
                if must:
                    if not union(a, b):
                        return False, 0  # required edges make a cycle
                    if x is not None and s < x:
                        return False, 0  # too weak, and required edges cannot be upgraded
                    parts -= 1
            for a, b, s, must in edges:
                if not must and (x is None or s >= x) and union(a, b):
                    parts -= 1  # strong enough without an upgrade
            if x is not None:
                for a, b, s, must in edges:
                    if not must and s < x <= 2 * s and union(a, b):
                        parts -= 1
                        used += 1  # needs an upgrade
            return parts == 1, used

        if not build(None)[0]:
            return -1  # a cycle of required edges, or the graph cannot be connected
        lo, hi = 0, 200_000  # doubled strengths are at most this
        while lo < hi:
            mid = (lo + hi + 1) // 2
            ok, used = build(mid)
            if ok and used <= k:
                lo = mid
            else:
                hi = mid - 1
        return lo

class Solution:
    def calcEquation(self, equations: List[List[str]], values: List[float], queries: List[List[str]]) -> List[float]:
        parent = {}
        ratio = {}  # ratio[x] = x / parent[x]; after find(x): x / root

        def find(x: str) -> str:
            if parent[x] == x:
                return x
            p = parent[x]
            root = find(p)  # after this call ratio[p] = p / root
            ratio[x] *= ratio[p]  # x / root = (x / p) * (p / root)
            parent[x] = root
            return root

        for (a, b), value in zip(equations, values):
            for v in (a, b):
                if v not in parent:
                    parent[v] = v
                    ratio[v] = 1.0
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[ra] = rb
                ratio[ra] = value * ratio[b] / ratio[a]  # ra / rb = (a / b) * (b / rb) / (a / ra)

        res = []
        for c, d in queries:
            if c not in parent or d not in parent or find(c) != find(d):
                res.append(-1.0)
            else:
                res.append(ratio[c] / ratio[d])  # (c / root) / (d / root)
        return res

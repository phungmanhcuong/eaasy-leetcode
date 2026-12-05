class Solution:
    def countCompleteComponents(self, n: int, edges: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        seen = set()
        complete = 0
        for s in range(n):
            if s in seen:
                continue
            nodes, degrees, stack = 0, 0, [s]  # degrees counts each edge twice
            seen.add(s)
            while stack:
                v = stack.pop()
                nodes += 1
                degrees += len(adj[v])
                for u in adj[v]:
                    if u not in seen:
                        seen.add(u)
                        stack.append(u)
            if degrees // 2 == nodes * (nodes - 1) // 2:
                complete += 1  # every pair is joined
        return complete

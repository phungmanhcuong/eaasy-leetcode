class Solution:
    def findRedundantConnection(self, edges: List[List[int]]) -> List[int]:
        adj = defaultdict(list)

        def connected(src: int, dst: int) -> bool:
            seen = {src}
            stack = [src]
            while stack:
                u = stack.pop()
                if u == dst:
                    return True
                for v in adj[u]:
                    if v not in seen:
                        seen.add(v)
                        stack.append(v)
            return False

        for u, v in edges:
            if connected(u, v):
                return [u, v]  # a path already exists: the edge is redundant
            adj[u].append(v)
            adj[v].append(u)
        return []

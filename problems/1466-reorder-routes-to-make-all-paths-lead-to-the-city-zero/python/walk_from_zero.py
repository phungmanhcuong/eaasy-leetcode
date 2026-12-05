class Solution:
    def minReorder(self, n: int, connections: List[List[int]]) -> int:
        adj = defaultdict(list)  # city -> (neighbour, 1 if the road points to the neighbour)
        for a, b in connections:
            adj[a].append((b, 1))  # road a -> b
            adj[b].append((a, 0))  # the same road seen from the other end
        seen = {0}
        stack = [0]
        changes = 0
        while stack:
            v = stack.pop()
            for u, away in adj[v]:
                if u not in seen:
                    seen.add(u)
                    changes += away  # the road points away from city 0: it must be turned around
                    stack.append(u)
        return changes

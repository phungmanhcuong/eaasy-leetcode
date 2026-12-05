class Solution:
    def reachableNodes(self, n: int, edges: List[List[int]], restricted: List[int]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        blocked = set(restricted) | {0}  # treat restricted nodes as already visited
        queue = deque([0])
        count = 0
        while queue:
            v = queue.popleft()
            count += 1
            for u in adj[v]:
                if u not in blocked:
                    blocked.add(u)
                    queue.append(u)
        return count

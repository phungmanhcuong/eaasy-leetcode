class Solution:
    def minScore(self, n: int, roads: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b, w in roads:
            adj[a].append((b, w))
            adj[b].append((a, w))
        seen, queue, best = {1}, deque([1]), inf
        while queue:
            for u, w in adj[queue.popleft()]:
                best = min(best, w)  # every road reachable from city 1 can be used
                if u not in seen:
                    seen.add(u)
                    queue.append(u)
        return best

class Solution:
    def frogPosition(self, n: int, edges: List[List[int]], t: int, target: int) -> float:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        seen = {1}
        queue = deque([(1, 0, 1.0)])  # (vertex, time, probability)
        while queue:
            v, time, p = queue.popleft()
            nxt = [u for u in adj[v] if u not in seen]  # the frog never goes back
            if v == target:
                # the frog must be on the target at time t: it arrives exactly then, or it is stuck there
                return p if time == t or (time < t and not nxt) else 0.0
            if time == t:
                continue
            for u in nxt:
                seen.add(u)
                queue.append((u, time + 1, p / len(nxt)))
        return 0.0

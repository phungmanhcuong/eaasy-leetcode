class Solution:
    def maxLen(self, n: int, edges: List[List[int]], label: str) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        seen = set()  # (used nodes, end a, end b) with a <= b
        queue = deque()
        for v in range(n):  # odd length: the middle is one node
            seen.add((1 << v, v, v))
            queue.append((1 << v, v, v))
        best = 1
        for a, b in edges:  # even length: the middle is an edge
            if label[a] == label[b]:
                state = (1 << a | 1 << b, min(a, b), max(a, b))
                if state not in seen:
                    seen.add(state)
                    queue.append(state)
                    best = 2
        while queue:
            mask, a, b = queue.popleft()
            for x in adj[a]:
                if mask >> x & 1:
                    continue
                for y in adj[b]:
                    if y == x or mask >> y & 1 or label[x] != label[y]:
                        continue  # both new ends must match
                    state = (mask | 1 << x | 1 << y, min(x, y), max(x, y))
                    if state not in seen:
                        seen.add(state)
                        best = max(best, bin(state[0]).count("1"))
                        queue.append(state)
        return best

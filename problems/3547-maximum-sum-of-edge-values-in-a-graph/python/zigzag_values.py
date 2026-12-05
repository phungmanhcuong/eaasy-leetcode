class Solution:
    def maxScore(self, n: int, edges: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        seen = [False] * n
        parts = []  # (is a cycle, size)
        for s in range(n):
            if seen[s]:
                continue
            seen[s] = True
            stack, size, degree_sum = [s], 0, 0
            while stack:
                v = stack.pop()
                size += 1
                degree_sum += len(adj[v])
                for u in adj[v]:
                    if not seen[u]:
                        seen[u] = True
                        stack.append(u)
            parts.append((degree_sum // 2 == size, size))  # as many edges as nodes: a cycle
        parts.sort(key=lambda p: (not p[0], -p[1]))  # cycles first, bigger first

        def zigzag(v, cycle: bool) -> int:
            """Score of values v (largest first) placed largest-in-the-middle, alternating sides."""
            s = len(v)
            if s < 2:
                return 0
            score = v[0] * v[1] + (v[0] * v[2] if s >= 3 else 0)  # the middle and its two neighbours
            score += sum(v[i] * v[i + 2] for i in range(1, s - 2))  # each side continues outward
            if cycle and s >= 3:
                score += v[-2] * v[-1]  # the two smallest close the cycle
            return score

        total, nxt = 0, n  # nxt: the largest value not handed out yet
        for cycle, size in parts:
            total += zigzag(list(range(nxt, nxt - size, -1)), cycle)
            nxt -= size
        return total

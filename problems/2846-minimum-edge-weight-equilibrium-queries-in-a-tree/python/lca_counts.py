class Solution:
    def minOperationsQueries(self, n: int, edges: List[List[int]], queries: List[List[int]]) -> List[int]:
        adj = defaultdict(list)
        for a, b, w in edges:
            adj[a].append((b, w))
            adj[b].append((a, w))
        levels = max(1, (n - 1).bit_length())
        up = [[0] * n for _ in range(levels)]  # up[j][v]: the 2^j-th ancestor of v
        depth = [0] * n
        cnt = [None] * n  # cnt[v][w]: edges of weight w on the path root -> v
        cnt[0] = [0] * 27
        queue = deque([0])
        while queue:  # BFS from the root fills parents, depths and counts
            v = queue.popleft()
            for u, w in adj[v]:
                if cnt[u] is None:
                    up[0][u] = v
                    depth[u] = depth[v] + 1
                    cnt[u] = cnt[v][:]
                    cnt[u][w] += 1
                    queue.append(u)
        for j in range(1, levels):
            prev = up[j - 1]
            up[j] = [prev[prev[v]] for v in range(n)]

        def lca(a: int, b: int) -> int:
            if depth[a] < depth[b]:
                a, b = b, a
            for j in range(levels - 1, -1, -1):
                if depth[a] - (1 << j) >= depth[b]:
                    a = up[j][a]  # lift a to b's depth
            if a == b:
                return a
            for j in range(levels - 1, -1, -1):
                if up[j][a] != up[j][b]:
                    a, b = up[j][a], up[j][b]
            return up[0][a]

        res = []
        for a, b in queries:
            c = lca(a, b)
            length = depth[a] + depth[b] - 2 * depth[c]
            most = max(cnt[a][w] + cnt[b][w] - 2 * cnt[c][w] for w in range(1, 27))  # weight w on the path
            res.append(length - most)  # keep the most common weight, change the rest
        return res

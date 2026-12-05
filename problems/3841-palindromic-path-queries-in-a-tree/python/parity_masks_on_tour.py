class Solution:
    def palindromePath(self, n: int, edges: List[List[int]], s: str, queries: List[str]) -> List[bool]:
        adj = [[] for _ in range(n)]
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        LOG = 17
        parent, depth = [0] * n, [0] * n
        tin, tout = [0] * n, [0] * n
        ch = list(s)
        base = [0] * n  # letter parity mask of the root-to-node path, before updates
        base[0] = 1 << (ord(ch[0]) - 97)
        seen = [False] * n
        seen[0] = True
        timer = 1
        stack = [(0, 0)]  # (node, how many neighbours already looked at)
        while stack:
            v, i = stack.pop()
            if i < len(adj[v]):
                stack.append((v, i + 1))
                u = adj[v][i]
                if not seen[u]:
                    seen[u] = True
                    parent[u], depth[u] = v, depth[v] + 1
                    base[u] = base[v] ^ (1 << (ord(ch[u]) - 97))
                    tin[u] = timer
                    timer += 1
                    stack.append((u, 0))
            else:
                tout[v] = timer - 1  # the subtree of v is tin[v] .. tout[v]
        up = [parent]
        for _ in range(1, LOG):
            prev = up[-1]
            up.append([prev[prev[v]] for v in range(n)])

        def lca(a: int, b: int) -> int:
            if depth[a] < depth[b]:
                a, b = b, a
            diff = depth[a] - depth[b]
            for j in range(LOG):
                if diff >> j & 1:
                    a = up[j][a]
            if a == b:
                return a
            for j in range(LOG - 1, -1, -1):
                if up[j][a] != up[j][b]:
                    a, b = up[j][a], up[j][b]
            return parent[a]

        fen = [0] * (n + 2)  # Fenwick tree over Euler-tour positions, XOR instead of sum

        def add(i: int, delta: int) -> None:  # XOR delta into every position from i on
            i += 1
            while i <= n + 1:
                fen[i] ^= delta
                i += i & -i

        def get(i: int) -> int:  # total change at position i
            i += 1
            r = 0
            while i > 0:
                r ^= fen[i]
                i -= i & -i
            return r

        res = []
        for q in queries:
            p = q.split()
            u = int(p[1])
            if p[0] == "update":
                delta = (1 << (ord(ch[u]) - 97)) ^ (1 << (ord(p[2]) - 97))
                ch[u] = p[2]
                if delta:  # every path through u's subtree changes by delta
                    add(tin[u], delta)
                    add(tout[u] + 1, delta)
            else:
                v = int(p[2])
                l = lca(u, v)
                mask = base[u] ^ get(tin[u]) ^ base[v] ^ get(tin[v]) ^ (1 << (ord(ch[l]) - 97))  # lca counted once
                res.append(bin(mask).count("1") <= 1)  # at most one letter with an odd count
        return res

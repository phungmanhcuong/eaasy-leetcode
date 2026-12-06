class LCA:
    """Lowest common ancestor by binary lifting: O(n log n) setup, O(log n) per query. parent[root] = -1."""

    def __init__(self, parent):
        n = len(parent)
        children = [[] for _ in range(n)]
        root = 0
        for v, p in enumerate(parent):
            if p < 0:
                root = v
            else:
                children[p].append(v)
        self.depth = [0] * n
        order = [root]
        for v in order:
            for c in children[v]:
                self.depth[c] = self.depth[v] + 1
                order.append(c)
        self.LOG = max(1, n.bit_length())
        self.up = [[p if p >= 0 else v for v, p in enumerate(parent)]]  # up[j][v] = 2^j-th ancestor
        for j in range(1, self.LOG):
            prev = self.up[-1]
            self.up.append([prev[prev[v]] for v in range(n)])

    def query(self, a: int, b: int) -> int:
        if self.depth[a] < self.depth[b]:
            a, b = b, a
        diff = self.depth[a] - self.depth[b]
        for j in range(self.LOG):
            if diff >> j & 1:
                a = self.up[j][a]  # lift a to b's depth
        if a == b:
            return a
        for j in range(self.LOG - 1, -1, -1):
            if self.up[j][a] != self.up[j][b]:
                a, b = self.up[j][a], self.up[j][b]  # lift both while they stay apart
        return self.up[0][a]

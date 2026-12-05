class Solution:
    def minimumTotalPrice(self, n: int, edges: List[List[int]], price: List[int], trips: List[List[int]]) -> int:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent, depth = [-2] * n, [0] * n
        parent[0] = -1
        order = [0]
        for v in order:
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u], depth[u] = v, depth[v] + 1
                    order.append(u)
        uses = [0] * n  # how many trips pass each node
        for a, b in trips:
            while a != b:  # climb the deeper end until the two meet
                if depth[a] >= depth[b]:
                    uses[a] += 1
                    a = parent[a]
                else:
                    uses[b] += 1
                    b = parent[b]
            uses[a] += 1  # the meeting node
        full, half = [0] * n, [0] * n  # best subtree totals if v keeps / halves its price
        for v in reversed(order):  # children before parents
            full[v] = uses[v] * price[v]
            half[v] = uses[v] * price[v] // 2
            for c in adj[v]:
                if c != parent[v]:
                    full[v] += min(full[c], half[c])
                    half[v] += full[c]  # neighbours of a halved node keep their price
        return min(full[0], half[0])

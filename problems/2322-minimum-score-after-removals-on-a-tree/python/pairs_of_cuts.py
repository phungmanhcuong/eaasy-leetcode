class Solution:
    def minimumScore(self, nums: List[int], edges: List[List[int]]) -> int:
        n = len(nums)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        parent = [-2] * n
        parent[0] = -1
        tin, tout, order = [0] * n, [0] * n, []
        stack = [0]
        while stack:  # preorder without recursion
            v = stack.pop()
            tin[v] = len(order)
            order.append(v)
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u] = v
                    stack.append(u)
        xor = nums[:]  # XOR of each subtree
        for v in reversed(order):  # children before parents
            tout[v] = max(tout[v], tin[v])
            if parent[v] >= 0:
                xor[parent[v]] ^= xor[v]
                tout[parent[v]] = max(tout[parent[v]], tout[v])

        def inside(a: int, b: int) -> bool:
            """Is b in a's subtree?"""
            return tin[a] <= tin[b] and tout[b] <= tout[a]

        total, best = xor[0], inf
        for u in range(1, n):  # cut the edges above u and above v
            for v in range(u + 1, n):
                if inside(u, v):
                    parts = (xor[v], xor[u] ^ xor[v], total ^ xor[u])
                elif inside(v, u):
                    parts = (xor[u], xor[v] ^ xor[u], total ^ xor[v])
                else:
                    parts = (xor[u], xor[v], total ^ xor[u] ^ xor[v])
                best = min(best, max(parts) - min(parts))
        return best

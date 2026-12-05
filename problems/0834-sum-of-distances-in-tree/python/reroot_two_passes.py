class Solution:
    def sumOfDistancesInTree(self, n: int, edges: List[List[int]]) -> List[int]:
        adj = [[] for _ in range(n)]
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        # an order in which every node comes after its parent (root 0), without recursion
        parent = [-1] * n
        order = [0]
        for u in order:
            for v in adj[u]:
                if v != parent[u]:
                    parent[v] = u
                    order.append(v)
        size = [1] * n  # nodes in the subtree
        res = [0] * n
        for u in reversed(order):  # children before parents
            p = parent[u]
            if p >= 0:
                size[p] += size[u]
                res[p] += res[u] + size[u]  # every node of the subtree is one edge farther from the parent
        # res[0] is now the true answer for the root; move the root down edge by edge
        for u in order[1:]:  # parents before children
            # size[u] nodes get one step closer, the other n - size[u] one step farther
            res[u] = res[parent[u]] - size[u] + (n - size[u])
        return res

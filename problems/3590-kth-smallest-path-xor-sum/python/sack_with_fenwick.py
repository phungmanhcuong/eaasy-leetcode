class Solution:
    def kthSmallest(self, par: List[int], vals: List[int], queries: List[List[int]]) -> List[int]:
        n = len(par)
        V = 1 << 17  # every XOR value is below this
        kids = [[] for _ in range(n)]
        for i in range(1, n):
            kids[par[i]].append(i)
        order = [0]  # BFS order: parents before children
        for v in order:
            order.extend(kids[v])
        xor = [0] * n
        xor[0] = vals[0]
        for v in order[1:]:
            xor[v] = xor[par[v]] ^ vals[v]
        size = [1] * n
        for v in reversed(order[1:]):
            size[par[v]] += size[v]
        heavy = [max(kids[v], key=lambda c: size[c]) if kids[v] else -1 for v in range(n)]  # biggest child
        tin, euler = [0] * n, []  # DFS numbering: a subtree is one block
        st = [0]
        while st:
            v = st.pop()
            tin[v] = len(euler)
            euler.append(v)
            st.extend(kids[v])
        asked = [[] for _ in range(n)]
        for t, (u, k) in enumerate(queries):
            asked[u].append((k, t))
        tree, count = [0] * (V + 1), [0] * V  # Fenwick tree of present values; how many nodes per value

        def change(value: int, d: int) -> None:
            before = count[value]
            count[value] += d
            if (before == 0) != (count[value] == 0):  # present / absent switched
                delta = 1 if count[value] else -1
                i = value + 1
                while i <= V:
                    tree[i] += delta
                    i += i & -i

        def kth(k: int) -> int:
            pos, step = 0, V
            while step:
                if pos + step <= V and tree[pos + step] < k:
                    pos += step
                    k -= tree[pos]
                step >>= 1
            return pos if pos < V else -1

        res = [0] * len(queries)
        stack = [(0, True, False)]  # (node, keep, children done)
        while stack:
            v, keep, done = stack.pop()
            if not done:
                stack.append((v, keep, True))
                if heavy[v] != -1:
                    stack.append((heavy[v], True, False))  # the big child keeps its values
                for c in kids[v]:
                    if c != heavy[v]:
                        stack.append((c, False, False))  # small children are done first and cleaned up
                continue
            change(xor[v], 1)
            for c in kids[v]:
                if c != heavy[v]:
                    for t in range(tin[c], tin[c] + size[c]):
                        change(xor[euler[t]], 1)  # add the small children's values again
            for k, t in asked[v]:
                res[t] = kth(k)
            if not keep:
                for t in range(tin[v], tin[v] + size[v]):
                    change(xor[euler[t]], -1)  # not kept: remove the whole subtree
        return res

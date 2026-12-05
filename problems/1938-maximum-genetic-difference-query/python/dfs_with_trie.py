class Solution:
    def maxGeneticDifference(self, parents: List[int], queries: List[List[int]]) -> List[int]:
        bits = 18  # values are below 2^18
        n = len(parents)
        kids = defaultdict(list)
        root = 0
        for i, p in enumerate(parents):
            if p == -1:
                root = i
            else:
                kids[p].append(i)
        asked = defaultdict(list)  # node -> indexes of its queries
        for qi, (node, _) in enumerate(queries):
            asked[node].append(qi)
        child = [[0, 0]]
        passing = [0]  # how many path values go through each trie node

        def update(value: int, delta: int) -> None:
            node = 0
            for b in range(bits - 1, -1, -1):
                bit = value >> b & 1
                if not child[node][bit]:
                    child[node][bit] = len(child)
                    child.append([0, 0])
                    passing.append(0)
                node = child[node][bit]
                passing[node] += delta

        def best(x: int) -> int:  # the largest x ^ value over the values on the path
            node = res = 0
            for b in range(bits - 1, -1, -1):
                want = (x >> b & 1) ^ 1
                nxt = child[node][want]
                if nxt and passing[nxt]:
                    res |= 1 << b
                    node = nxt
                else:
                    node = child[node][want ^ 1]
            return res

        res = [0] * len(queries)
        update(root, 1)
        for qi in asked[root]:
            res[qi] = best(queries[qi][1])
        stack = [(root, iter(kids[root]))]  # the DFS path, without recursion
        while stack:
            v, it = stack[-1]
            u = next(it, None)
            if u is None:
                stack.pop()
                update(v, -1)  # leaving v: it is no longer on the path
                continue
            update(u, 1)  # u joins the path
            for qi in asked[u]:
                res[qi] = best(queries[qi][1])
            stack.append((u, iter(kids[u])))
        return res

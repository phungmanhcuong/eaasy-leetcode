class Solution:
    def getCoprimes(self, nums: List[int], edges: List[List[int]]) -> List[int]:
        n = len(nums)
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        coprime = {v: [w for w in range(1, 51) if gcd(v, w) == 1] for v in range(1, 51)}
        by_value = defaultdict(list)  # value -> ancestors with it, (depth, node), deepest last
        res = [-1] * n
        by_value[nums[0]].append((0, 0))
        stack = [(0, -1, 0, iter(adj[0]))]  # the DFS path, without recursion
        while stack:
            v, parent, depth, children = stack[-1]
            u = next(children, None)
            if u is None:
                stack.pop()  # leaving v: it is no longer an ancestor
                by_value[nums[v]].pop()
                continue
            if u == parent:
                continue
            candidates = [by_value[w][-1] for w in coprime[nums[u]] if by_value[w]]
            res[u] = max(candidates)[1] if candidates else -1  # the deepest coprime ancestor
            by_value[nums[u]].append((depth + 1, u))  # u is now on the path
            stack.append((u, v, depth + 1, iter(adj[u])))
        return res

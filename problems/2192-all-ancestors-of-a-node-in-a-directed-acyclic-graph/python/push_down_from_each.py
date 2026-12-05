class Solution:
    def getAncestors(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        children = defaultdict(list)
        for a, b in edges:
            children[a].append(b)
        res = [[] for _ in range(n)]
        for a in range(n):  # in increasing order, so every list comes out sorted
            seen = set()
            stack = list(children[a])
            while stack:
                v = stack.pop()
                if v not in seen:
                    seen.add(v)
                    res[v].append(a)  # a can reach v, so a is an ancestor of v
                    stack.extend(children[v])
        return res

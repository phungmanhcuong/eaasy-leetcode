class Solution:
    def countPairs(self, n: int, edges: List[List[int]]) -> int:
        parent = list(range(n))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        for a, b in edges:
            parent[find(a)] = find(b)
        pairs = seen = 0  # seen: nodes in the groups already counted
        for s in Counter(find(i) for i in range(n)).values():
            pairs += s * seen  # every node here pairs with every node in an earlier group
            seen += s
        return pairs

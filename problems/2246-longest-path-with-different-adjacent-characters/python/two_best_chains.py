class Solution:
    def longestPath(self, parent: List[int], s: str) -> int:
        n = len(parent)
        children = defaultdict(list)
        for i in range(1, n):
            children[parent[i]].append(i)
        order = [0]  # parents before children; walk it backwards for children first
        for v in order:
            order.extend(children[v])
        chain = [1] * n  # longest downward chain starting at each node (in nodes)
        best = 1
        for v in reversed(order):
            a = b = 0  # the two longest chains among children with a different letter
            for c in children[v]:
                if s[c] != s[v]:
                    if chain[c] > a:
                        a, b = chain[c], a
                    elif chain[c] > b:
                        b = chain[c]
            chain[v] = 1 + a
            best = max(best, 1 + a + b)  # the path bends at v
        return best

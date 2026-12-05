class Solution:
    def countPairs(self, n: int, edges: List[List[int]], queries: List[int]) -> List[int]:
        degree = [0] * (n + 1)
        shared = Counter()  # edges between the same two nodes
        for a, b in edges:
            degree[a] += 1
            degree[b] += 1
            shared[min(a, b), max(a, b)] += 1
        sorted_deg = sorted(degree[1:])
        res = []
        for limit in queries:
            count, lo, hi = 0, 0, n - 1
            while lo < hi:  # pairs with deg(a) + deg(b) > limit
                if sorted_deg[lo] + sorted_deg[hi] > limit:
                    count += hi - lo  # sorted_deg[hi] works with every value from lo to hi - 1
                    hi -= 1
                else:
                    lo += 1
            for (a, b), c in shared.items():
                if degree[a] + degree[b] > limit >= degree[a] + degree[b] - c:
                    count -= 1  # the shared edges were counted twice: the real count is too small
            res.append(count)
        return res

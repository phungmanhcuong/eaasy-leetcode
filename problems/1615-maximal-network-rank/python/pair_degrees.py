class Solution:
    def maximalNetworkRank(self, n: int, roads: List[List[int]]) -> int:
        degree = [0] * n
        linked = set()
        for a, b in roads:
            degree[a] += 1
            degree[b] += 1
            linked.add((a, b))
            linked.add((b, a))
        # a road between the two cities belongs to both, but counts only once
        return max((degree[a] + degree[b] - ((a, b) in linked)
                    for a in range(n) for b in range(a + 1, n)), default=0)

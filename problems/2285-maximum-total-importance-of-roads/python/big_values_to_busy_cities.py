class Solution:
    def maximumImportance(self, n: int, roads: List[List[int]]) -> int:
        degree = [0] * n
        for a, b in roads:
            degree[a] += 1
            degree[b] += 1
        return sum(d * v for v, d in enumerate(sorted(degree), start=1))  # busiest cities get the largest values

class Solution:
    def numberOfSets(self, n: int, maxDistance: int, roads: List[List[int]]) -> int:
        count = 0
        for mask in range(1 << n):  # the branches we keep
            kept = [i for i in range(n) if mask >> i & 1]
            d = [[0 if i == j else inf for j in range(n)] for i in range(n)]
            for a, b, w in roads:
                if mask >> a & 1 and mask >> b & 1:  # both ends are kept
                    d[a][b] = d[b][a] = min(d[a][b], w)
            for m in kept:  # Floyd-Warshall: allow paths through branch m
                for i in kept:
                    for j in kept:
                        if d[i][m] + d[m][j] < d[i][j]:
                            d[i][j] = d[i][m] + d[m][j]
            if all(d[i][j] <= maxDistance for i in kept for j in kept):
                count += 1
        return count

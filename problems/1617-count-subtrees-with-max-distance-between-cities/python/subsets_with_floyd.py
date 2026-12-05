class Solution:
    def countSubgraphsForEachDiameter(self, n: int, edges: List[List[int]]) -> List[int]:
        dist = [[0 if i == j else 1000 for j in range(n)] for i in range(n)]
        for a, b in edges:
            dist[a - 1][b - 1] = dist[b - 1][a - 1] = 1
        for k in range(n):  # Floyd-Warshall: shortest distances between all pairs
            for i in range(n):
                for j in range(n):
                    if dist[i][k] + dist[k][j] < dist[i][j]:
                        dist[i][j] = dist[i][k] + dist[k][j]
        res = [0] * (n - 1)
        for mask in range(1, 1 << n):
            cities = [i for i in range(n) if mask >> i & 1]
            if len(cities) < 2:
                continue
            inside = sum(1 for a, b in edges if mask >> (a - 1) & 1 and mask >> (b - 1) & 1)
            if inside != len(cities) - 1:
                continue  # in a tree, a connected subset has exactly size - 1 edges
            diameter = max(dist[i][j] for i in cities for j in cities)  # the path stays inside the subtree
            res[diameter - 1] += 1
        return res

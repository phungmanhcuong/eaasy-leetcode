class Solution:
    def minScoreTriangulation(self, values: List[int]) -> int:
        n = len(values)
        # cost[i][j]: cheapest triangulation of the polygon formed by the vertices i, i+1, ..., j
        cost = [[0] * n for _ in range(n)]
        for gap in range(2, n):
            for i in range(n - gap):
                j = i + gap
                # the triangle that sits on the edge (i, j) has its third corner at some k between them
                cost[i][j] = min(
                    cost[i][k] + cost[k][j] + values[i] * values[k] * values[j] for k in range(i + 1, j)
                )
        return cost[0][n - 1]

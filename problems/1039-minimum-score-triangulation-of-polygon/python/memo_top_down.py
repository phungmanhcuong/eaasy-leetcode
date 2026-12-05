class Solution:
    def minScoreTriangulation(self, values: List[int]) -> int:
        @cache
        def solve(i: int, j: int) -> int:
            if j - i < 2:
                return 0  # an edge: nothing to triangulate
            return min(solve(i, k) + solve(k, j) + values[i] * values[k] * values[j] for k in range(i + 1, j))

        return solve(0, len(values) - 1)

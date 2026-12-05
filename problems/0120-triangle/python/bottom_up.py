class Solution:
    def minimumTotal(self, triangle: List[List[int]]) -> int:
        n = len(triangle)
        best = [0] * (n + 1)  # best[c]: cheapest path from row r, position c down to the base (0 below the base)
        for r in range(n - 1, -1, -1):
            for c in range(r + 1):  # left to right: best[c + 1] is still the value from the row below
                best[c] = triangle[r][c] + min(best[c], best[c + 1])
        return best[0]

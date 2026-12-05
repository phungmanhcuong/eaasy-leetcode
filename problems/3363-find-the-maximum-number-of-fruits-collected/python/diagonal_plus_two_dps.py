class Solution:
    def maxCollectedFruits(self, fruits: List[List[int]]) -> int:
        n = len(fruits)

        def upper_path(g) -> int:
            """Most fruit going from (0, n-1) down to (n-1, n-1), staying above the diagonal."""
            best = [[-1] * n for _ in range(n)]
            best[0][n - 1] = g[0][n - 1]
            for i in range(1, n - 1):
                for j in range(max(i + 1, n - 1 - i), n):  # above the diagonal and reachable
                    prev = max(best[i - 1][pj] for pj in (j - 1, j, j + 1) if 0 <= pj < n)
                    if prev >= 0:
                        best[i][j] = prev + g[i][j]
            return best[n - 2][n - 1]  # the last step goes onto the diagonal corner, already counted

        diagonal = sum(fruits[i][i] for i in range(n))  # the first child must walk the diagonal
        flipped = [list(col) for col in zip(*fruits)]  # the bottom-left child, after flipping the grid
        return diagonal + upper_path(fruits) + upper_path(flipped)

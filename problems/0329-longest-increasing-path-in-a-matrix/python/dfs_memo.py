class Solution:
    def longestIncreasingPath(self, matrix: List[List[int]]) -> int:
        m, n = len(matrix), len(matrix[0])

        @cache
        def longest(r: int, c: int) -> int:
            """Longest increasing path that starts at (r, c)."""
            best = 1  # the cell alone
            for nr, nc in ((r + 1, c), (r - 1, c), (r, c + 1), (r, c - 1)):
                if 0 <= nr < m and 0 <= nc < n and matrix[nr][nc] > matrix[r][c]:
                    best = max(best, 1 + longest(nr, nc))  # step to a strictly larger neighbour
            return best

        return max(longest(r, c) for r in range(m) for c in range(n))

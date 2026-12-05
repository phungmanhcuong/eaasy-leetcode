class Solution:
    def maxSumSubmatrix(self, matrix: List[List[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        total = [[0] * (n + 1) for _ in range(m + 1)]  # 2-D prefix sums (problem 304)
        for r in range(m):
            for c in range(n):
                total[r + 1][c + 1] = total[r][c + 1] + total[r + 1][c] - total[r][c] + matrix[r][c]
        best = -inf
        for r1 in range(m):
            for r2 in range(r1 + 1, m + 1):
                for c1 in range(n):
                    for c2 in range(c1 + 1, n + 1):
                        s = total[r2][c2] - total[r1][c2] - total[r2][c1] + total[r1][c1]
                        if best < s <= k:
                            best = s
        return best

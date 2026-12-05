class Solution:
    def mostFrequentPrime(self, mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])

        def is_prime(x: int) -> bool:
            return x > 1 and all(x % d for d in range(2, isqrt(x) + 1))

        count = Counter()
        for r in range(m):
            for c in range(n):
                for dr, dc in ((0, 1), (1, 1), (1, 0), (1, -1), (0, -1), (-1, -1), (-1, 0), (-1, 1)):
                    v, i, j = mat[r][c], r + dr, c + dc
                    while 0 <= i < m and 0 <= j < n:
                        v = v * 10 + mat[i][j]  # add the next digit
                        if is_prime(v):
                            count[v] += 1  # only numbers above 10 get here
                        i, j = i + dr, j + dc
        if not count:
            return -1
        return max(count, key=lambda v: (count[v], v))  # most frequent, then the larger

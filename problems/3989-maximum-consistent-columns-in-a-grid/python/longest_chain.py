class Solution:
    def maxConsistentColumns(self, grid: List[List[int]], limit: int) -> int:
        cols = list(zip(*grid))  # cols[j] = column j as a tuple
        n = len(cols)
        best = [1] * n  # longest good choice of columns ending with column b
        for b in range(n):
            for a in range(b):
                if best[a] + 1 > best[b] and all(abs(x - y) <= limit for x, y in zip(cols[a], cols[b])):
                    best[b] = best[a] + 1  # every row is close between a and b
        return max(best)

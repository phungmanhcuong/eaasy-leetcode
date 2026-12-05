class Solution:
    def uniquePaths(self, m: int, n: int) -> int:
        ways = [1] * n  # ways[c]: paths to the cell in column c of the current row; first row: all 1
        for _ in range(1, m):
            for c in range(1, n):
                ways[c] += ways[c - 1]  # from above (old ways[c]) + from the left (new ways[c - 1])
        return ways[n - 1]

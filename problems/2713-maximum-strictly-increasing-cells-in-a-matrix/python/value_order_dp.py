class Solution:
    def maxIncreasingCells(self, mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])
        by_value = defaultdict(list)
        for r in range(m):
            for c in range(n):
                by_value[mat[r][c]].append((r, c))
        row_best, col_best = [0] * m, [0] * n  # the longest path ending in each row / column so far
        best = 0
        for v in sorted(by_value):  # small values first
            group = by_value[v]
            here = [1 + max(row_best[r], col_best[c]) for r, c in group]  # read the old bests first
            for (r, c), h in zip(group, here):  # then update them for the next values
                row_best[r] = max(row_best[r], h)
                col_best[c] = max(col_best[c], h)
                best = max(best, h)
        return best

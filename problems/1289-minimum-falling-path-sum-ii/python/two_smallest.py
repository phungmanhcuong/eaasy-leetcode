class Solution:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        best, second, best_col = 0, 0, -1  # smallest and second smallest sums so far, and where the smallest ended
        for row in grid:
            sums = [v + (second if c == best_col else best) for c, v in enumerate(row)]  # avoid the same column
            order = sorted(range(len(row)), key=sums.__getitem__)
            best_col = order[0]
            best = sums[order[0]]
            second = sums[order[1]] if len(row) > 1 else inf
        return best

class Solution:
    def maximumRows(self, matrix: List[List[int]], numSelect: int) -> int:
        n = len(matrix[0])
        row_masks = [sum(1 << c for c in range(n) if row[c]) for row in matrix]  # the columns where each row has a 1
        best = 0
        for cols in combinations(range(n), numSelect):
            chosen = sum(1 << c for c in cols)
            best = max(best, sum(1 for m in row_masks if m & chosen == m))  # every 1 of the row is chosen
        return best

class Solution:
    def champagneTower(self, poured: int, query_row: int, query_glass: int) -> float:
        row = [float(poured)]  # total amount that reaches each glass of the current row
        for _ in range(query_row):
            below = [0.0] * (len(row) + 1)
            for c, amount in enumerate(row):
                excess = amount - 1.0  # a glass keeps one cup
                if excess > 0:
                    below[c] += excess / 2
                    below[c + 1] += excess / 2
            row = below
        return min(1.0, row[query_glass])

class Solution:
    def champagneTower(self, poured: int, query_row: int, query_glass: int) -> float:
        row = [0.0] * (query_row + 1)
        row[0] = float(poured)
        for r in range(query_row):
            # right to left: glass c + 1 of the next row is written before glass c of this row is replaced
            for c in range(r, -1, -1):
                half = max(0.0, row[c] - 1.0) / 2
                row[c + 1] += half
                row[c] = half  # becomes the left child's share from this parent
        return min(1.0, row[query_glass])

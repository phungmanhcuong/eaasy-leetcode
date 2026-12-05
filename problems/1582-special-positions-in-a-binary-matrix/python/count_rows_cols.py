class Solution:
    def numSpecial(self, mat: List[List[int]]) -> int:
        row_ones = [sum(row) for row in mat]
        col_ones = [sum(col) for col in zip(*mat)]
        return sum(
            1
            for r, row in enumerate(mat)
            for c, v in enumerate(row)
            if v and row_ones[r] == 1 and col_ones[c] == 1  # the only 1 in its row and in its column
        )

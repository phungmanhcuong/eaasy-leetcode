class Solution:
    def goodSubsetofBinaryMatrix(self, grid: List[List[int]]) -> List[int]:
        first_row = {}  # column mask -> first row with it
        for r, row in enumerate(grid):
            mask = sum(bit << c for c, bit in enumerate(row))
            if mask == 0:
                return [r]  # a row of zeros is good on its own
            first_row.setdefault(mask, r)
        for a, x in first_row.items():
            for b, y in first_row.items():
                if a & b == 0:  # no column with two 1s
                    return sorted([x, y])
        return []

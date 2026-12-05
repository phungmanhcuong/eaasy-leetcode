class Solution:
    def firstCompleteIndex(self, arr: List[int], mat: List[List[int]]) -> int:
        m, n = len(mat), len(mat[0])
        where = {mat[r][c]: (r, c) for r in range(m) for c in range(n)}
        row_painted, col_painted = [0] * m, [0] * n
        for i, v in enumerate(arr):
            r, c = where[v]
            row_painted[r] += 1
            col_painted[c] += 1
            if row_painted[r] == n or col_painted[c] == m:
                return i  # a whole row or column is painted
        return -1

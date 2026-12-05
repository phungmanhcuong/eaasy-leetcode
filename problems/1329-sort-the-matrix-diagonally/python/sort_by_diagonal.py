class Solution:
    def diagonalSort(self, mat: List[List[int]]) -> List[List[int]]:
        m, n = len(mat), len(mat[0])
        diagonals = defaultdict(list)  # row - column -> its values
        for r in range(m):
            for c in range(n):
                diagonals[r - c].append(mat[r][c])
        for values in diagonals.values():
            values.sort(reverse=True)  # pop() then gives the smallest first
        return [[diagonals[r - c].pop() for c in range(n)] for r in range(m)]

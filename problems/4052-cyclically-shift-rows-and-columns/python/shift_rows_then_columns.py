class Solution:
    def cyclicShift(self, n: int, grid: List[List[int]], rowShift: List[int], colShift: List[int]) -> List[List[int]]:
        rows = [[grid[i][(j + rowShift[i]) % n] for j in range(n)] for i in range(n)]  # left shift of each row
        return [[rows[(i + colShift[j]) % n][j] for j in range(n)] for i in range(n)]  # upward shift of each column

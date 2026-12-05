class Solution:
    def minSwaps(self, grid: List[List[int]]) -> int:
        n = len(grid)
        zeros = []  # zeros at the end of each row
        for row in grid:
            z = 0
            while z < n and row[n - 1 - z] == 0:
                z += 1
            zeros.append(z)
        swaps = 0
        for i in range(n):
            need = n - 1 - i  # row i must be zero after the diagonal
            j = next((j for j in range(i, n) if zeros[j] >= need), None)
            if j is None:
                return -1  # no row below can go here
            swaps += j - i  # move row j up to position i, one neighbour swap at a time
            zeros.insert(i, zeros.pop(j))
        return swaps

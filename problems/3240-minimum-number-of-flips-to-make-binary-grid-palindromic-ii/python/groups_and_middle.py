class Solution:
    def minFlips(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        flips = 0
        for i in range(m // 2):
            for j in range(n // 2):  # a group of 4 mirror cells
                ones = grid[i][j] + grid[i][n - 1 - j] + grid[m - 1 - i][j] + grid[m - 1 - i][n - 1 - j]
                flips += min(ones, 4 - ones)  # all 0s or all 1s
        pairs = []  # mirror pairs on the middle row / column
        if m % 2:
            pairs += [(grid[m // 2][j], grid[m // 2][n - 1 - j]) for j in range(n // 2)]
        if n % 2:
            pairs += [(grid[i][n // 2], grid[m - 1 - i][n // 2]) for i in range(m // 2)]
        mismatched = sum(1 for a, b in pairs if a != b)
        one_pairs = sum(1 for a, b in pairs if a == b == 1)
        if m % 2 and n % 2:
            flips += grid[m // 2][n // 2]  # the centre cell must be 0
        if one_pairs % 2 and mismatched == 0:
            flips += 2  # break one pair of 1s to keep the total a multiple of 4
        else:
            flips += mismatched  # a mismatched pair can absorb the odd pair of 1s
        return flips

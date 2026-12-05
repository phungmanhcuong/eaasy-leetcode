class Solution:
    def numberOfSubmatrices(self, grid: List[List[str]]) -> int:
        m, n = len(grid), len(grid[0])
        xs = [[0] * (n + 1) for _ in range(m + 1)]  # X count in the top-left i x j block
        ys = [[0] * (n + 1) for _ in range(m + 1)]
        count = 0
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                c = grid[i - 1][j - 1]
                xs[i][j] = (c == "X") + xs[i - 1][j] + xs[i][j - 1] - xs[i - 1][j - 1]
                ys[i][j] = (c == "Y") + ys[i - 1][j] + ys[i][j - 1] - ys[i - 1][j - 1]
                count += xs[i][j] == ys[i][j] > 0
        return count

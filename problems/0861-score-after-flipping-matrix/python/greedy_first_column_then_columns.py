class Solution:
    def matrixScore(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        score = m << (n - 1)  # after the row flips the leading bit of every row is 1
        for c in range(1, n):
            # a row was flipped iff its first bit was 0: the bit seen now is grid[r][c] XOR that flip
            ones = sum(row[c] == row[0] for row in grid)
            ones = max(ones, m - ones)  # flip the column if zeros are in the majority
            score += ones << (n - 1 - c)
        return score

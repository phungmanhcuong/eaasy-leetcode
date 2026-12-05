class Solution:
    def countNegatives(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        r, c, count = m - 1, 0, 0
        while r >= 0 and c < n:
            if grid[r][c] < 0:
                count += n - c  # this cell and everything to its right in the row are negative
                r -= 1
            else:
                c += 1  # this column is non-negative from here up
        return count

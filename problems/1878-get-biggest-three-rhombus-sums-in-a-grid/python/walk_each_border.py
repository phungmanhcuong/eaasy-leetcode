class Solution:
    def getBiggestThree(self, grid: List[List[int]]) -> List[int]:
        m, n = len(grid), len(grid[0])
        sums = set()
        for r in range(m):
            for c in range(n):
                sums.add(grid[r][c])  # a rhombus of size 0 is a single cell
                k = 1
                while r - k >= 0 and r + k < m and c - k >= 0 and c + k < n:
                    total = 0
                    for i in range(k):  # walk the four sides from the corners
                        total += grid[r - k + i][c + i] + grid[r + i][c + k - i]
                        total += grid[r + k - i][c - i] + grid[r - i][c - k + i]
                    sums.add(total)
                    k += 1
        return sorted(sums, reverse=True)[:3]

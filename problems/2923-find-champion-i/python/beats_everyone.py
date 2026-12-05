class Solution:
    def findChampion(self, grid: List[List[int]]) -> int:
        n = len(grid)
        return next(a for a in range(n) if sum(grid[a]) == n - 1)  # beats every other team

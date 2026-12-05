class Solution:
    def maxSum(self, grid: List[List[int]], limits: List[int], k: int) -> int:
        pool = []
        for row, limit in zip(grid, limits):
            pool += sorted(row, reverse=True)[:limit]  # this row's largest numbers
        return sum(sorted(pool, reverse=True)[:k])

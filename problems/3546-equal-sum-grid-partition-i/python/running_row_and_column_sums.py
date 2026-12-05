class Solution:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        total = sum(map(sum, grid))
        row_sums = [sum(r) for r in grid]
        col_sums = [sum(c) for c in zip(*grid)]
        for sums in (row_sums, col_sums):
            run = 0
            for s in sums[:-1]:  # both parts must be non-empty
                run += s
                if run * 2 == total:
                    return True
        return False

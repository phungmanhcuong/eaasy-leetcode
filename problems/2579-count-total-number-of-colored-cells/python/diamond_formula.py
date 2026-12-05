class Solution:
    def coloredCells(self, n: int) -> int:
        return 2 * n * (n - 1) + 1  # the centre plus 4 new cells per ring, ring k adding 4k

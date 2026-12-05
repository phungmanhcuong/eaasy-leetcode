class Solution:
    def maximumTotalSum(self, maximumHeight: List[int]) -> int:
        total, prev = 0, inf  # prev: the height given to the previous (taller) tower
        for limit in sorted(maximumHeight, reverse=True):
            height = min(limit, prev - 1)  # within its limit, and different from all taller ones
            if height <= 0:
                return -1  # no positive height left
            total += height
            prev = height
        return total

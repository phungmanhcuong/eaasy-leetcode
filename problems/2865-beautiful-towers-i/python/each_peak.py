class Solution:
    def maximumSumOfHeights(self, heights: List[int]) -> int:
        n = len(heights)
        best = 0
        for peak in range(n):
            total = heights[peak]
            for side in (range(peak - 1, -1, -1), range(peak + 1, n)):
                h = heights[peak]
                for i in side:
                    h = min(h, heights[i])  # never taller than the tower closer to the peak
                    total += h
            best = max(best, total)
        return best

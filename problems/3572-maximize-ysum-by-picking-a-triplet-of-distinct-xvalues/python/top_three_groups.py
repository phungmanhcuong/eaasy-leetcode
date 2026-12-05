class Solution:
    def maxSumDistinctTriplet(self, x: List[int], y: List[int]) -> int:
        best = {}  # x value -> its largest y
        for a, b in zip(x, y):
            best[a] = max(best.get(a, b), b)
        if len(best) < 3:
            return -1  # not enough different x values
        return sum(sorted(best.values(), reverse=True)[:3])

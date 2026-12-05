class Solution:
    def minimumLines(self, stockPrices: List[List[int]]) -> int:
        p = sorted(stockPrices)  # by day
        lines = 1 if len(p) > 1 else 0
        for (x0, y0), (x1, y1), (x2, y2) in zip(p, p[1:], p[2:]):
            if (y1 - y0) * (x2 - x1) != (y2 - y1) * (x1 - x0):  # the slope changed (compared without dividing)
                lines += 1
        return lines

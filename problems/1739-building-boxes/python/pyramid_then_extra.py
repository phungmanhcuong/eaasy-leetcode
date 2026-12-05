class Solution:
    def minimumBoxes(self, n: int) -> int:
        total = floor = h = 0  # boxes in the complete pyramid, its floor boxes, its height
        while total + (h + 1) * (h + 2) // 2 <= n:  # add layer h + 1 while the whole pyramid still fits
            h += 1
            floor = h * (h + 1) // 2  # a triangle of side h
            total += floor
        left, extra = n - total, 0
        while left > 0:  # the j-th extra floor box supports a column of j boxes
            extra += 1
            left -= extra
        return floor + extra

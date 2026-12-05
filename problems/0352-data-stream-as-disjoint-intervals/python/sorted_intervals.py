class SummaryRanges:
    def __init__(self):
        self.intervals = []  # [start, end], sorted, disjoint and not adjacent

    def addNum(self, value: int) -> None:
        iv = self.intervals
        i = bisect_right(iv, [value, inf])  # index of the first interval that starts after value
        if i > 0 and iv[i - 1][1] >= value:
            return  # already covered
        joins_left = i > 0 and iv[i - 1][1] == value - 1
        joins_right = i < len(iv) and iv[i][0] == value + 1
        if joins_left and joins_right:
            iv[i - 1][1] = iv[i][1]  # value bridges two intervals
            del iv[i]
        elif joins_left:
            iv[i - 1][1] = value
        elif joins_right:
            iv[i][0] = value
        else:
            iv.insert(i, [value, value])

    def getIntervals(self) -> List[List[int]]:
        return [interval[:] for interval in self.intervals]

class SummaryRanges:
    def __init__(self):
        self.values = set()

    def addNum(self, value: int) -> None:
        self.values.add(value)

    def getIntervals(self) -> List[List[int]]:
        res = []
        for v in sorted(self.values):
            if res and res[-1][1] == v - 1:
                res[-1][1] = v  # v continues the current run
            else:
                res.append([v, v])
        return res

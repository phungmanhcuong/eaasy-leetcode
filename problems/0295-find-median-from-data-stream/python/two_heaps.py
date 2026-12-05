class MedianFinder:
    def __init__(self):
        self.low = []  # smaller half as a max-heap: values are stored negated
        self.high = []  # larger half as a min-heap

    def addNum(self, num: int) -> None:
        heappush(self.low, -num)  # 1. into the lower half ...
        heappush(self.high, -heappop(self.low))  # 2. ... and its largest value moves up
        if len(self.high) > len(self.low):
            heappush(self.low, -heappop(self.high))  # 3. keep the sizes equal, or low one larger

    def findMedian(self) -> float:
        if len(self.low) > len(self.high):
            return float(-self.low[0])
        return (-self.low[0] + self.high[0]) / 2

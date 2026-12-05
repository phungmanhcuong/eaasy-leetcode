class MedianFinder:
    def __init__(self):
        self.sorted = []

    def addNum(self, num: int) -> None:
        insort(self.sorted, num)  # binary search for the position, then an O(n) shift

    def findMedian(self) -> float:
        n = len(self.sorted)
        if n % 2:
            return float(self.sorted[n // 2])
        return (self.sorted[n // 2 - 1] + self.sorted[n // 2]) / 2

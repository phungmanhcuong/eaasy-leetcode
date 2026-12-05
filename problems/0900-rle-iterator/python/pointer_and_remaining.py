class RLEIterator:
    def __init__(self, encoding: List[int]):
        self.encoding = list(encoding)
        self.index = 0  # the current run is encoding[index] copies of encoding[index + 1]

    def next(self, n: int) -> int:
        enc = self.encoding
        while self.index < len(enc) and enc[self.index] < n:
            n -= enc[self.index]  # use up the whole run and move on
            self.index += 2
        if self.index >= len(enc):
            return -1  # exhausted
        enc[self.index] -= n  # the last element consumed lies inside this run
        return enc[self.index + 1]

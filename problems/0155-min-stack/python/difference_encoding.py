class MinStack:
    def __init__(self):
        self.diffs = []  # value minus the minimum BEFORE this push
        self.low = 0

    def push(self, val: int) -> None:
        if not self.diffs:
            self.diffs.append(0)
            self.low = val
        else:
            self.diffs.append(val - self.low)  # negative exactly when val becomes the new minimum
            self.low = min(self.low, val)

    def pop(self) -> None:
        diff = self.diffs.pop()
        if diff < 0:
            self.low -= diff  # the popped value was the minimum: restore the one before it

    def top(self) -> int:
        diff = self.diffs[-1]
        return self.low if diff < 0 else self.low + diff  # a negative entry means: the top is the minimum itself

    def getMin(self) -> int:
        return self.low

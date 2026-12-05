class MinStack:
    def __init__(self):
        self.values = []
        self.minima = []  # non-increasing from bottom to top

    def push(self, val: int) -> None:
        self.values.append(val)
        if not self.minima or val <= self.minima[-1]:  # <=: a second copy of the minimum is recorded too
            self.minima.append(val)

    def pop(self) -> None:
        if self.values.pop() == self.minima[-1]:
            self.minima.pop()

    def top(self) -> int:
        return self.values[-1]

    def getMin(self) -> int:
        return self.minima[-1]

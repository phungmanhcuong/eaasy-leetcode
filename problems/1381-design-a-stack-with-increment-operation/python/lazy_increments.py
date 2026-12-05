class CustomStack:
    def __init__(self, maxSize: int):
        self.max_size = maxSize
        self.values = []
        self.pending = []  # pending[i]: extra amount for elements 0 .. i, not yet applied

    def push(self, x: int) -> None:
        if len(self.values) < self.max_size:
            self.values.append(x)
            self.pending.append(0)

    def pop(self) -> int:
        if not self.values:
            return -1
        extra = self.pending.pop()
        if self.pending:
            self.pending[-1] += extra  # the increment also covered everything below
        return self.values.pop() + extra

    def increment(self, k: int, val: int) -> None:
        top = min(k, len(self.values)) - 1  # the highest position the increment reaches
        if top >= 0:
            self.pending[top] += val

class DinnerPlates:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.stacks = []
        self.open = []  # min-heap of indices that may have room (entries may be stale)

    def push(self, val: int) -> None:
        # discard stale entries: stacks that were trimmed away or are full again
        while self.open and (
            self.open[0] >= len(self.stacks) or len(self.stacks[self.open[0]]) == self.capacity
        ):
            heapq.heappop(self.open)
        if not self.open:
            heapq.heappush(self.open, len(self.stacks))
            self.stacks.append([])
        self.stacks[self.open[0]].append(val)  # the leftmost stack with room

    def pop(self) -> int:
        while self.stacks and not self.stacks[-1]:
            self.stacks.pop()  # trim empty stacks at the right end
        return self.popAtStack(len(self.stacks) - 1)

    def popAtStack(self, index: int) -> int:
        if not 0 <= index < len(self.stacks) or not self.stacks[index]:
            return -1
        heapq.heappush(self.open, index)  # this stack has room now
        return self.stacks[index].pop()

class FreqStack:
    def __init__(self):
        self.count = defaultdict(int)  # value -> copies currently in the stack
        self.levels = []  # levels[f - 1]: the values pushed for the f-th time, in order

    def push(self, val: int) -> None:
        self.count[val] += 1
        f = self.count[val]
        if f > len(self.levels):
            self.levels.append([])
        self.levels[f - 1].append(val)  # this copy lives on level f

    def pop(self) -> int:
        val = self.levels[-1].pop()  # the highest frequency present, the most recent value that reached it
        if not self.levels[-1]:
            self.levels.pop()
        self.count[val] -= 1
        return val

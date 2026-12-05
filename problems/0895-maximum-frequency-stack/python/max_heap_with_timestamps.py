class FreqStack:
    def __init__(self):
        self.count = defaultdict(int)
        self.heap = []  # (-frequency at the time of the push, -push time, value)
        self.time = 0

    def push(self, val: int) -> None:
        self.count[val] += 1
        heappush(self.heap, (-self.count[val], -self.time, val))
        self.time += 1

    def pop(self) -> int:
        val = heappop(self.heap)[2]
        self.count[val] -= 1
        return val

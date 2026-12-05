class LFUCache:
    def __init__(self, capacity: int):
        self.capacity = capacity
        self.entries = {}  # key -> [value, frequency, time of last use]
        self.clock = 0

    def get(self, key: int) -> int:
        e = self.entries.get(key)
        if e is None:
            return -1
        self.clock += 1
        e[1] += 1
        e[2] = self.clock
        return e[0]

    def put(self, key: int, value: int) -> None:
        if self.capacity == 0:
            return
        self.clock += 1
        e = self.entries.get(key)
        if e is not None:
            e[0] = value
            e[1] += 1
            e[2] = self.clock
            return
        if len(self.entries) == self.capacity:
            # smallest (frequency, last use)
            victim = min(self.entries, key=lambda k: (self.entries[k][1], self.entries[k][2]))
            del self.entries[victim]
        self.entries[key] = [value, 1, self.clock]

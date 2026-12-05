class Router:
    def __init__(self, memoryLimit: int):
        self.limit = memoryLimit
        self.queue = deque()  # packets in arrival order
        self.present = set()  # catches duplicates
        self.times = defaultdict(list)  # destination -> timestamps
        self.gone = defaultdict(int)  # how many of those already left

    def addPacket(self, source: int, destination: int, timestamp: int) -> bool:
        key = (source, destination, timestamp)
        if key in self.present:
            return False
        if len(self.queue) == self.limit:
            self.forwardPacket()  # full: drop the oldest
        self.queue.append(key)
        self.present.add(key)
        self.times[destination].append(timestamp)
        return True

    def forwardPacket(self) -> List[int]:
        if not self.queue:
            return []
        p = self.queue.popleft()
        self.present.discard(p)
        self.gone[p[1]] += 1  # the oldest packet of this destination left
        return list(p)

    def getCount(self, destination: int, startTime: int, endTime: int) -> int:
        a, lo = self.times[destination], self.gone[destination]
        return bisect_right(a, endTime, lo) - bisect_left(a, startTime, lo)

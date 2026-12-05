class MyCalendarThree:
    MAX = 1_000_000_000

    def __init__(self):
        # nodes are created only where bookings reach; ids follow the heap numbering
        self.best = defaultdict(int)  # maximum count inside the node's range
        self.added = defaultdict(int)  # +1s that cover the whole node (never pushed down)

    def book(self, startTime: int, endTime: int) -> int:
        self._add(1, 0, self.MAX, startTime, endTime - 1)  # the event covers the unit slots start .. end - 1
        return self.best[1]

    def _add(self, node: int, lo: int, hi: int, l: int, r: int) -> None:
        if r < lo or hi < l:
            return
        if l <= lo and hi <= r:
            self.best[node] += 1
            self.added[node] += 1
            return
        mid = (lo + hi) // 2
        self._add(2 * node, lo, mid, l, r)
        self._add(2 * node + 1, mid + 1, hi, l, r)
        self.best[node] = self.added[node] + max(self.best[2 * node], self.best[2 * node + 1])

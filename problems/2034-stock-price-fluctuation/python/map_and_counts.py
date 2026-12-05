class StockPrice:
    def __init__(self):
        self.price_at = {}  # timestamp -> price
        self.latest = 0
        self.high = []  # (-price, timestamp); stale entries are skipped when read
        self.low = []  # (price, timestamp)

    def update(self, timestamp: int, price: int) -> None:
        self.price_at[timestamp] = price
        self.latest = max(self.latest, timestamp)
        heapq.heappush(self.high, (-price, timestamp))
        heapq.heappush(self.low, (price, timestamp))

    def current(self) -> int:
        return self.price_at[self.latest]

    def maximum(self) -> int:
        while -self.high[0][0] != self.price_at[self.high[0][1]]:
            heapq.heappop(self.high)  # this price was corrected later: throw it away
        return -self.high[0][0]

    def minimum(self) -> int:
        while self.low[0][0] != self.price_at[self.low[0][1]]:
            heapq.heappop(self.low)
        return self.low[0][0]

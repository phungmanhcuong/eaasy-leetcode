class UndergroundSystem:
    def __init__(self):
        self.open = {}  # id -> (station, time)
        self.trips = defaultdict(lambda: [0, 0])  # (start, end) -> [total time, count]

    def checkIn(self, id: int, stationName: str, t: int) -> None:
        self.open[id] = (stationName, t)

    def checkOut(self, id: int, stationName: str, t: int) -> None:
        start, t0 = self.open.pop(id)
        stats = self.trips[start, stationName]  # direction matters: (A, B) is not (B, A)
        stats[0] += t - t0
        stats[1] += 1

    def getAverageTime(self, startStation: str, endStation: str) -> float:
        total, count = self.trips[startStation, endStation]
        return total / count

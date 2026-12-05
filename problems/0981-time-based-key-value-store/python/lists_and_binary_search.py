class TimeMap:
    def __init__(self):
        self.times = defaultdict(list)  # increasing timestamps per key
        self.values = defaultdict(list)  # the value stored at each of them

    def set(self, key: str, value: str, timestamp: int) -> None:
        self.times[key].append(timestamp)
        self.values[key].append(value)

    def get(self, key: str, timestamp: int) -> str:
        if key not in self.times:
            return ""
        i = bisect_right(self.times[key], timestamp)  # first timestamp larger than the query
        return self.values[key][i - 1] if i else ""

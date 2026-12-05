class FrequencyTracker:
    def __init__(self):
        self.count = Counter()  # number -> how often it is there
        self.with_freq = Counter()  # frequency -> how many numbers have it

    def _move(self, number: int, change: int) -> None:
        old = self.count[number]
        self.with_freq[old] -= 1  # it leaves its old frequency...
        self.with_freq[old + change] += 1  # ...and joins the new one
        self.count[number] = old + change

    def add(self, number: int) -> None:
        self._move(number, 1)

    def deleteOne(self, number: int) -> None:
        if self.count[number] > 0:
            self._move(number, -1)

    def hasFrequency(self, frequency: int) -> bool:
        return self.with_freq[frequency] > 0

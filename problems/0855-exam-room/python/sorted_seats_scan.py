class ExamRoom:
    def __init__(self, n: int):
        self.n = n
        self.seats = []  # occupied seat numbers, ascending

    def seat(self) -> int:
        choice = 0
        if self.seats:
            best = self.seats[0]  # sitting at seat 0: the distance is the whole leading gap
            for prev, cur in zip(self.seats, self.seats[1:]):
                dist = (cur - prev) // 2  # the middle of an inner gap
                if dist > best:  # strict: on ties the earlier (lower-numbered) choice stays
                    best, choice = dist, prev + dist
            if self.n - 1 - self.seats[-1] > best:
                choice = self.n - 1  # the trailing gap also counts in full
        insort(self.seats, choice)
        return choice

    def leave(self, p: int) -> None:
        self.seats.remove(p)

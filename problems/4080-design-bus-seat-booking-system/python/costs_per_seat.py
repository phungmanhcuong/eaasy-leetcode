class BusBooking:
    def __init__(self, n: int):
        self.cost = {}  # booked seat -> what it cost when booked
        self.total = 0

    def toggle(self, seat: str) -> None:
        if seat in self.cost:
            self.total -= self.cost.pop(seat)  # freeing removes its cost
            return
        letter, row = seat[0], seat[1:]
        neighbour = {"A": "B", "D": "C"}.get(letter)
        c = 3 if neighbour and neighbour + row in self.cost else 1  # window seat next to a booked middle seat
        self.cost[seat] = c
        self.total += c

    def getTotalTime(self) -> int:
        return self.total

    def getMinTime(self) -> int:
        return len(self.cost)  # book windows before middles: every seat costs 1

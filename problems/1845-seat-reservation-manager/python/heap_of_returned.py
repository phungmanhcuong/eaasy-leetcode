class SeatManager:
    def __init__(self, n: int):
        self.returned = []  # seats given back, smallest on top
        self.next = 1  # seats from here on were never handed out

    def reserve(self) -> int:
        if self.returned:
            return heapq.heappop(self.returned)  # a returned seat is always smaller than `next`
        self.next += 1
        return self.next - 1

    def unreserve(self, seatNumber: int) -> None:
        heapq.heappush(self.returned, seatNumber)

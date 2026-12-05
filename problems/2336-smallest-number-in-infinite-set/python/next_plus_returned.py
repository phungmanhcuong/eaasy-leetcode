class SmallestInfiniteSet:
    def __init__(self):
        self.next = 1  # every number >= next is still in the set
        self.returned = []  # numbers < next that came back (a min-heap)
        self.in_heap = set()

    def popSmallest(self) -> int:
        if self.returned:
            x = heapq.heappop(self.returned)  # a returned number is smaller than next
            self.in_heap.remove(x)
            return x
        self.next += 1
        return self.next - 1

    def addBack(self, num: int) -> None:
        if num < self.next and num not in self.in_heap:  # only numbers that were taken out, and only once
            self.in_heap.add(num)
            heapq.heappush(self.returned, num)

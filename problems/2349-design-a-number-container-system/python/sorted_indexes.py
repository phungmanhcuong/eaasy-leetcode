class NumberContainers:
    def __init__(self):
        self.at = {}  # index -> number
        self.where = defaultdict(list)  # number -> min-heap of indexes (some may be out of date)

    def change(self, index: int, number: int) -> None:
        self.at[index] = number
        heapq.heappush(self.where[number], index)

    def find(self, number: int) -> int:
        heap = self.where[number]
        while heap and self.at[heap[0]] != number:
            heapq.heappop(heap)  # that index was changed later: throw it away
        return heap[0] if heap else -1

class FoodRatings:
    def __init__(self, foods: List[str], cuisines: List[str], ratings: List[int]):
        self.rating = dict(zip(foods, ratings))
        self.cuisine_of = dict(zip(foods, cuisines))
        self.heaps = defaultdict(list)  # cuisine -> heap of (-rating, name); old entries are skipped later
        for f, c, r in zip(foods, cuisines, ratings):
            heapq.heappush(self.heaps[c], (-r, f))

    def changeRating(self, food: str, newRating: int) -> None:
        self.rating[food] = newRating
        heapq.heappush(self.heaps[self.cuisine_of[food]], (-newRating, food))

    def highestRated(self, cuisine: str) -> str:
        heap = self.heaps[cuisine]
        while -heap[0][0] != self.rating[heap[0][1]]:
            heapq.heappop(heap)  # an old rating: throw it away
        return heap[0][1]  # highest rating; ties go to the smaller name

import functools


@functools.total_ordering
class _Place:
    """Ordered so that a better place counts as smaller: higher score, then the smaller name."""

    def __init__(self, name: str, score: int):
        self.name, self.score = name, score

    def __lt__(self, other: "_Place") -> bool:
        return (self.score, other.name) > (other.score, self.name)


@functools.total_ordering
class _Reversed:
    """Wraps a place so that a min-heap gives the worst place first."""

    def __init__(self, place: _Place):
        self.place = place

    def __lt__(self, other: "_Reversed") -> bool:
        return other.place < self.place


class SORTracker:
    def __init__(self):
        self.top = []  # the best i places seen so far; the worst of them first
        self.rest = []  # all other places; the best of them first

    def add(self, name: str, score: int) -> None:
        heapq.heappush(self.top, _Reversed(_Place(name, score)))
        heapq.heappush(self.rest, heapq.heappop(self.top).place)  # top keeps its size; the worst moves down

    def get(self) -> str:
        place = heapq.heappop(self.rest)  # the i-th best place
        heapq.heappush(self.top, _Reversed(place))
        return place.name

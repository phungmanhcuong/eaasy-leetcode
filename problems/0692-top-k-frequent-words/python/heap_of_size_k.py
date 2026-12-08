import functools


@functools.total_ordering
class _Entry:
    """Heap item ordered so that the WORST word is the smallest: lowest count, then alphabetically last."""

    __slots__ = ("count", "word")

    def __init__(self, count: int, word: str):
        self.count = count
        self.word = word

    def __lt__(self, other: "_Entry") -> bool:
        if self.count != other.count:
            return self.count < other.count
        return self.word > other.word


class Solution:
    def topKFrequent(self, words: List[str], k: int) -> List[str]:
        heap = []
        for word, count in Counter(words).items():
            heappush(heap, _Entry(count, word))
            if len(heap) > k:
                heappop(heap)  # evict the worst
        res = []
        while heap:
            res.append(heappop(heap).word)  # worst first
        return res[::-1]

class Solution:
    def reorganizeString(self, s: str) -> str:
        heap = [(-k, c) for c, k in Counter(s).items()]  # most copies left on top
        heapify(heap)
        res = []
        held = None  # the entry of the letter placed last: kept out of the heap for one round
        while heap:
            k, c = heappop(heap)
            res.append(c)
            if held and held[0] < 0:
                heappush(heap, held)  # it may be used again now
            held = (k + 1, c)  # one copy fewer (counts are negated)
        return "".join(res) if len(res) == len(s) else ""  # letters left over: impossible

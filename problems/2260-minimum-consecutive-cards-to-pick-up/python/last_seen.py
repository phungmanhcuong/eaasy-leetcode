class Solution:
    def minimumCardPickup(self, cards: List[int]) -> int:
        last = {}  # value -> its latest index
        best = inf
        for i, x in enumerate(cards):
            if x in last:
                best = min(best, i - last[x] + 1)  # the closest earlier copy gives the shortest run
            last[x] = i
        return -1 if best == inf else best

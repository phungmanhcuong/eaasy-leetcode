class Solution:
    def minArrivalsToDiscard(self, arrivals: List[int], w: int, m: int) -> int:
        kept = [False] * len(arrivals)
        in_window = Counter()  # kept items per type in the last w days
        discarded = 0
        for i, t in enumerate(arrivals):
            if i >= w and kept[i - w]:
                in_window[arrivals[i - w]] -= 1  # that day left the window
            if in_window[t] < m:
                kept[i] = True
                in_window[t] += 1
            else:
                discarded += 1  # no room for this type
        return discarded

class Solution:
    def maxTwoEvents(self, events: List[List[int]]) -> int:
        events = sorted(events)  # by start time
        starts = [s for s, _, _ in events]
        best_from = [0] * (len(events) + 1)  # the best single value among events i..n-1
        for i in range(len(events) - 1, -1, -1):
            best_from[i] = max(best_from[i + 1], events[i][2])
        best = 0
        for _, end, value in events:
            j = bisect_right(starts, end)  # the first event starting after this one ends
            best = max(best, value + best_from[j])  # best_from[n] = 0: this event alone
        return best

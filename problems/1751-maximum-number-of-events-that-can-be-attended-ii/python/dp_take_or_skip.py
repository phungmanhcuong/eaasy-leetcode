class Solution:
    def maxValue(self, events: List[List[int]], k: int) -> int:
        events = sorted(events)  # by start day
        starts = [s for s, _, _ in events]
        n = len(events)
        nxt = [bisect_right(starts, end) for _, end, _ in events]  # first event starting after this one ends
        best = [[0] * (k + 1) for _ in range(n + 1)]  # best[i][left]: most value from events i.. with `left` picks
        for i in range(n - 1, -1, -1):
            value = events[i][2]
            for left in range(1, k + 1):
                best[i][left] = max(best[i + 1][left], value + best[nxt[i]][left - 1])  # skip it, or take it
        return best[0][k]

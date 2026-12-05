class Solution:
    def minGroups(self, intervals: List[List[int]]) -> int:
        events = sorted([(l, 1) for l, _ in intervals] + [(r + 1, -1) for _, r in intervals])
        open_now = best = 0
        for _, change in events:  # an end at r frees its place only after r (at r + 1)
            open_now += change
            best = max(best, open_now)
        return best

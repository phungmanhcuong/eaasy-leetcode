class Solution:
    def countIntersectingIntervals(self, intervals: List[List[int]]) -> int:
        n = len(intervals)
        starts = sorted(s for s, _ in intervals)
        apart = sum(n - bisect_right(starts, e) for _, e in intervals)  # intervals that start after this one ends
        return n * (n - 1) // 2 - apart

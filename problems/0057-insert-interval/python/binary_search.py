class Solution:
    def insert(self, intervals: List[List[int]], newInterval: List[int]) -> List[List[int]]:
        start, end = newInterval
        # first: first interval whose END is >= the new start (first one not entirely before)
        first = bisect_left(intervals, start, key=lambda iv: iv[1])
        # after: first interval whose START is > the new end (first one entirely after)
        after = bisect_right(intervals, end, key=lambda iv: iv[0])
        if first < after:  # intervals first..after-1 overlap: only the outer two decide the bounds
            start = min(start, intervals[first][0])
            end = max(end, intervals[after - 1][1])
        return intervals[:first] + [[start, end]] + intervals[after:]

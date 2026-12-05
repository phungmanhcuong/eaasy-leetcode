class Solution:
    def countIntersectingIntervals(self, intervals: List[List[int]]) -> int:
        n = len(intervals)
        return sum(1 for i in range(n) for j in range(i + 1, n)
                   if max(intervals[i][0], intervals[j][0]) <= min(intervals[i][1], intervals[j][1]))  # they share a point

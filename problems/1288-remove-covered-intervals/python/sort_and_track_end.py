class Solution:
    def removeCoveredIntervals(self, intervals: List[List[int]]) -> int:
        kept = 0
        farthest = -inf  # largest end among the intervals seen so far
        # by start; for equal starts the longer interval first, so it can cover the shorter ones
        for _, end in sorted(intervals, key=lambda x: (x[0], -x[1])):
            if end > farthest:
                kept += 1  # it sticks out past everything before it: not covered
                farthest = end
        return kept

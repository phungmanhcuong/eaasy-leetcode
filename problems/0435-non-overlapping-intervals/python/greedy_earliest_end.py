class Solution:
    def eraseOverlapIntervals(self, intervals: List[List[int]]) -> int:
        kept = 0
        last_end = -inf
        for start, end in sorted(intervals, key=lambda iv: iv[1]):  # earliest end first
            if start >= last_end:  # starts when or after the last kept interval ends
                kept += 1
                last_end = end
        return len(intervals) - kept

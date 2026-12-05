class Solution:
    def minEnergy(self, n: int, brightness: int, intervals: List[List[int]]) -> int:
        per_time = (brightness + 2) // 3  # fewest bulbs that light enough positions
        covered = 0  # time units inside at least one interval
        start, end = -1, -2
        for s, e in sorted(intervals):
            if s > end + 1:  # a gap: close the current block
                covered += end - start + 1
                start, end = s, e
            else:
                end = max(end, e)
        covered += end - start + 1
        return covered * per_time

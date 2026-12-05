class Solution:
    def findRightInterval(self, intervals: List[List[int]]) -> List[int]:
        res = []
        for _, end in intervals:
            best = -1
            for j, (start, _) in enumerate(intervals):
                if start >= end and (best == -1 or start < intervals[best][0]):
                    best = j  # a smaller qualifying start
            res.append(best)
        return res

class Solution:
    def findRightInterval(self, intervals: List[List[int]]) -> List[int]:
        starts = sorted((iv[0], i) for i, iv in enumerate(intervals))  # (start, original index)
        res = []
        for _, end in intervals:
            k = bisect_left(starts, (end, -1))  # first start >= end
            res.append(starts[k][1] if k < len(starts) else -1)
        return res

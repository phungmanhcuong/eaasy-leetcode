class Solution:
    def aggregateTimeSeries(self, series1: List[List[int]], series2: List[List[int]]) -> List[List[int]]:
        res, i, j = [], 0, 0
        while i < len(series1) or j < len(series2):
            t1 = series1[i][0] if i < len(series1) else inf
            t2 = series2[j][0] if j < len(series2) else inf
            t = min(t1, t2)  # the next timestamp in either series
            v1 = series1[i][1] if i < len(series1) else 0  # series1's next value at or after t
            v2 = series2[j][1] if j < len(series2) else 0
            res.append([t, v1 + v2])
            if t1 == t:
                i += 1
            if t2 == t:
                j += 1
        return res

class Solution:
    def filterOccupiedIntervals(self, occupiedIntervals: List[List[int]], freeStart: int, freeEnd: int) -> List[List[int]]:
        merged = []
        for s, e in sorted(occupiedIntervals):
            if merged and s <= merged[-1][1] + 1:  # overlaps or touches
                merged[-1][1] = max(merged[-1][1], e)
            else:
                merged.append([s, e])
        res = []
        for s, e in merged:
            if s <= freeStart - 1:
                res.append([s, min(e, freeStart - 1)])  # the part before the free range
            if freeEnd + 1 <= e:
                res.append([max(s, freeEnd + 1), e])  # the part after it
        return res

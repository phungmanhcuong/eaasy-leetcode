class Solution:
    def partitionLabels(self, s: str) -> List[int]:
        first, last = {}, {}
        for i, c in enumerate(s):
            first.setdefault(c, i)
            last[c] = i
        intervals = sorted((first[c], last[c]) for c in first)
        res = []
        start, end = intervals[0]
        for lo, hi in intervals:
            if lo > end:  # no overlap with the part being built: close it
                res.append(end - start + 1)
                start, end = lo, hi
            else:
                end = max(end, hi)
        res.append(end - start + 1)
        return res

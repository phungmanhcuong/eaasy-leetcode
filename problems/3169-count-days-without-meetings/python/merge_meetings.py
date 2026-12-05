class Solution:
    def countDays(self, days: int, meetings: List[List[int]]) -> int:
        busy = 0
        start = end = None  # the merged block being built
        for s, e in sorted(meetings):
            if end is None or s > end:  # a gap: close the current block
                if end is not None:
                    busy += end - start + 1
                start, end = s, e
            else:
                end = max(end, e)  # overlaps: extend the block
        busy += end - start + 1
        return days - busy

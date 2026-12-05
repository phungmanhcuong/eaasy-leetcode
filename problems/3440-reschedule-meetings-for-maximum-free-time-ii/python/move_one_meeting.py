class Solution:
    def maxFreeTime(self, eventTime: int, startTime: List[int], endTime: List[int]) -> int:
        n = len(startTime)
        gap = [s - e for s, e in zip(startTime + [eventTime], [0] + endTime)]  # n + 1 gaps
        pref = [0] * (n + 2)  # pref[i]: largest of gap[0 .. i-1]
        for i, g in enumerate(gap):
            pref[i + 1] = max(pref[i], g)
        suf = [0] * (n + 2)  # suf[i]: largest of gap[i ..]
        for i in range(n, -1, -1):
            suf[i] = max(suf[i + 1], gap[i])
        best = 0
        for i in range(n):
            length = endTime[i] - startTime[i]
            joined = gap[i] + gap[i + 1]  # meeting i's own gaps always join
            if max(pref[i], suf[i + 2]) >= length:  # it fits into a gap elsewhere
                joined += length
            best = max(best, joined)
        return best

class Solution:
    def maxEarnings(self, meetings: List[List[int]]) -> int:
        m = sorted(meetings, key=lambda x: x[1])  # by end time
        ends = [e for _, e, _ in m]
        pref_best = []  # best open-chain value among meetings 0 .. i (in end order)
        best = -inf
        for i, (s, e, r) in enumerate(m):
            k = bisect_right(ends, s, 0, i) - 1  # meetings that end by the time this one starts
            before = pref_best[k] if k >= 0 else None
            open_value = r - e  # this meeting is the first of the chain
            if before is not None:
                open_value = max(open_value, before + r - (e - s))  # a middle meeting: revenue minus its length
                best = max(best, before + r + s)  # the last meeting
            best = max(best, r)  # just this meeting
            pref_best.append(max(pref_best[-1], open_value) if pref_best else open_value)
        return best

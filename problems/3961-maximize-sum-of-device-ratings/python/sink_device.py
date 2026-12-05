class Solution:
    def maxRatings(self, units: List[List[int]]) -> int:
        if len(units[0]) == 1:
            return sum(d[0] for d in units)  # moving a unit only empties its device
        overall_min, seconds = inf, []
        for d in units:
            a, b = sorted(d)[:2]  # smallest and second smallest unit
            overall_min = min(overall_min, a)
            seconds.append(b)
        return overall_min + sum(seconds) - min(seconds)  # one device takes all the small units

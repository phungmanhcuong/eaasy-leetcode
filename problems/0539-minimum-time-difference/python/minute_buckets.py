class Solution:
    def findMinDifference(self, timePoints: List[str]) -> int:
        if len(timePoints) > 1440:
            return 0  # more times than minutes in a day: two of them are equal
        seen = [False] * 1440
        for t in timePoints:
            m = int(t[:2]) * 60 + int(t[3:])
            if seen[m]:
                return 0  # the same time twice
            seen[m] = True
        present = [m for m in range(1440) if seen[m]]
        best = present[0] + 1440 - present[-1]  # the pair across midnight
        for a, b in zip(present, present[1:]):
            best = min(best, b - a)
        return best

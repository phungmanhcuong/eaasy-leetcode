class Solution:
    def maxDistance(self, s: str, k: int) -> int:
        best = 0
        for good in ("NE", "NW", "SE", "SW"):  # the two directions we walk towards
            g = b = 0
            for c in s:
                if c in good:
                    g += 1
                else:
                    b += 1
                best = max(best, g - b + 2 * min(k, b))  # each change: bad -> good
        return best

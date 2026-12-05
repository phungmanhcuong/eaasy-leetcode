class Solution:
    def maxPointsInsideSquare(self, points: List[List[int]], s: str) -> int:
        first = {}  # closest distance per tag
        limit = inf  # the square must stay below every tag's second-closest distance
        for (x, y), t in zip(points, s):
            d = max(abs(x), abs(y))  # smallest square that holds it
            if d < first.get(t, inf):
                limit = min(limit, first.get(t, inf))  # the old closest becomes a second-closest
                first[t] = d
            else:
                limit = min(limit, d)
        return sum(1 for d in first.values() if d < limit)

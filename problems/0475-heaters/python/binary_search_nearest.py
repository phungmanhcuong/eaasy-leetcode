class Solution:
    def findRadius(self, houses: List[int], heaters: List[int]) -> int:
        h = sorted(heaters)
        radius = 0
        for house in houses:
            k = bisect_left(h, house)  # first heater at or to the right of the house
            right = h[k] - house if k < len(h) else inf
            left = house - h[k - 1] if k > 0 else inf
            radius = max(radius, min(left, right))  # the worst house decides
        return radius

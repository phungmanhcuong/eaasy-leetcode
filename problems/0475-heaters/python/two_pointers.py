class Solution:
    def findRadius(self, houses: List[int], heaters: List[int]) -> int:
        he = sorted(heaters)
        radius = 0
        j = 0  # the heater nearest to the current house; it never moves left as the houses move right
        for house in sorted(houses):
            while j + 1 < len(he) and abs(he[j + 1] - house) <= abs(he[j] - house):
                j += 1
            radius = max(radius, abs(he[j] - house))
        return radius

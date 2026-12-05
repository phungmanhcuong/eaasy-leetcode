class Solution:
    def visiblePoints(self, points: List[List[int]], angle: int, location: List[int]) -> int:
        from math import atan2, degrees

        x0, y0 = location
        on_spot = 0
        angles = []
        for x, y in points:
            if x == x0 and y == y0:
                on_spot += 1  # always visible, whatever the direction
            else:
                angles.append(degrees(atan2(y - y0, x - x0)))
        angles.sort()
        angles += [a + 360 for a in angles]  # a second lap, so a view can cross the 180/-180 line
        best = left = 0
        for right in range(len(angles)):
            while angles[right] - angles[left] > angle + 1e-9:
                left += 1  # too wide: drop points from the left
            best = max(best, right - left + 1)
        return min(best, len(angles) // 2) + on_spot

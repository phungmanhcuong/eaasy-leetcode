class Solution:
    def numPoints(self, darts: List[List[int]], r: int) -> int:
        best = 1  # a circle around any single dart
        for i, (x1, y1) in enumerate(darts):
            for x2, y2 in darts[i + 1 :]:
                dx, dy = x2 - x1, y2 - y1
                d2 = dx * dx + dy * dy
                if d2 > 4 * r * r or d2 == 0:
                    continue  # too far apart for one circle, or the same point
                mx, my = (x1 + x2) / 2, (y1 + y2) / 2
                h = sqrt(r * r - d2 / 4)  # distance from the midpoint to each centre
                d = sqrt(d2)
                for sign in (-1, 1):  # the two centres, on either side of the pair
                    cx, cy = mx - sign * h * dy / d, my + sign * h * dx / d
                    inside = sum((px - cx) ** 2 + (py - cy) ** 2 <= r * r + 1e-7 for px, py in darts)
                    best = max(best, inside)  # small tolerance above for rounding
        return best

class Solution:
    def countLatticePoints(self, circles: List[List[int]]) -> int:
        points = set()
        for cx, cy, r in circles:  # only the box around each circle can hold its points
            for x in range(cx - r, cx + r + 1):
                for y in range(cy - r, cy + r + 1):
                    if (x - cx) ** 2 + (y - cy) ** 2 <= r * r:
                        points.add((x, y))  # a set counts shared points once
        return len(points)

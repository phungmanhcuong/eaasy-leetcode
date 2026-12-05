class Solution:
    def checkStraightLine(self, coordinates: List[List[int]]) -> bool:
        (x0, y0), (x1, y1) = coordinates[:2]
        dx, dy = x1 - x0, y1 - y0  # direction of the line through the first two points
        # every other point must give a vector parallel to that direction
        return all(dx * (y - y0) - dy * (x - x0) == 0 for x, y in coordinates[2:])

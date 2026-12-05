class Solution:
    def checkOverlap(self, radius: int, xCenter: int, yCenter: int, x1: int, y1: int, x2: int, y2: int) -> bool:
        # the point of the rectangle closest to the centre: clamp each coordinate into the rectangle
        dx = max(x1, min(xCenter, x2)) - xCenter
        dy = max(y1, min(yCenter, y2)) - yCenter
        return dx * dx + dy * dy <= radius * radius  # compare squares: no square root needed

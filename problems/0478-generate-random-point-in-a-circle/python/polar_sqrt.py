class Solution:
    def __init__(self, radius: float, x_center: float, y_center: float):
        self.radius = radius
        self.cx = x_center
        self.cy = y_center

    def randPoint(self) -> List[float]:
        angle = 2 * math.pi * random.random()
        dist = self.radius * sqrt(random.random())  # the square root spreads the points evenly by area
        return [self.cx + dist * math.cos(angle), self.cy + dist * math.sin(angle)]

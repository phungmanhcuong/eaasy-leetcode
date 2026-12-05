class Solution:
    def __init__(self, radius: float, x_center: float, y_center: float):
        self.radius = radius
        self.cx = x_center
        self.cy = y_center

    def randPoint(self) -> List[float]:
        r = self.radius
        while True:
            dx = random.uniform(-r, r)  # uniform in the bounding square
            dy = random.uniform(-r, r)
            if dx * dx + dy * dy <= r * r:
                return [self.cx + dx, self.cy + dy]  # inside the circle: accept

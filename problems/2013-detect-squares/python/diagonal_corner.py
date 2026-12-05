class DetectSquares:
    def __init__(self):
        self.seen = Counter()  # point -> how many times it was added

    def add(self, point: List[int]) -> None:
        self.seen[tuple(point)] += 1

    def count(self, point: List[int]) -> int:
        x, y = point
        total = 0
        for (px, py), c in list(self.seen.items()):  # (px, py) is the corner opposite the query
            if px != x and abs(px - x) == abs(py - y):  # a diagonal of a square with positive area
                total += c * self.seen.get((px, y), 0) * self.seen.get((x, py), 0)
        return total

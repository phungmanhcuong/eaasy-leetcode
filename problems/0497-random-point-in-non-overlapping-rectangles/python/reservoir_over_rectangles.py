class Solution:
    def __init__(self, rects: List[List[int]]):
        self.rects = rects

    def pick(self) -> List[int]:
        chosen = None
        seen = 0  # integer points in the rectangles looked at so far
        for r in self.rects:
            points = (r[2] - r[0] + 1) * (r[3] - r[1] + 1)
            seen += points
            if random.randrange(seen) < points:  # probability points / seen
                chosen = r
        return [random.randint(chosen[0], chosen[2]), random.randint(chosen[1], chosen[3])]

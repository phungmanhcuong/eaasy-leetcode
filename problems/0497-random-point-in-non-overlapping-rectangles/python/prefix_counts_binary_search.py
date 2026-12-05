class Solution:
    def __init__(self, rects: List[List[int]]):
        self.rects = rects
        # prefix[i]: number of integer points in rectangles 0..i (borders included)
        self.prefix = list(accumulate((x2 - x1 + 1) * (y2 - y1 + 1) for x1, y1, x2, y2 in rects))

    def pick(self) -> List[int]:
        target = random.randrange(self.prefix[-1])  # index of a point: 0 .. total - 1
        i = bisect_right(self.prefix, target)  # first rectangle whose prefix count exceeds target
        x1, y1, x2, _ = self.rects[i]
        offset = target - (self.prefix[i - 1] if i else 0)  # index of the point inside this rectangle
        width = x2 - x1 + 1
        return [x1 + offset % width, y1 + offset // width]

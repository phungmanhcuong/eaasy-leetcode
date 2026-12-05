class RangeModule:
    def __init__(self):
        self.ranges = []  # disjoint, non-touching, sorted half-open ranges (start, end)

    def addRange(self, left: int, right: int) -> None:
        before, after = [], []
        for start, end in self.ranges:
            if end < left:
                before.append((start, end))  # entirely before, not even touching
            elif start > right:
                after.append((start, end))
            else:
                left, right = min(left, start), max(right, end)  # overlaps or touches: absorb it
        self.ranges = before + [(left, right)] + after

    def queryRange(self, left: int, right: int) -> bool:
        # ranges never touch, so one of them must contain the whole query
        return any(start <= left and right <= end for start, end in self.ranges)

    def removeRange(self, left: int, right: int) -> None:
        kept = []
        for start, end in self.ranges:
            if end <= left or start >= right:
                kept.append((start, end))  # untouched
                continue
            if start < left:
                kept.append((start, left))  # the part that sticks out on the left survives
            if end > right:
                kept.append((right, end))
        self.ranges = kept

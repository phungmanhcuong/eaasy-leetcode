class RangeModule:
    def __init__(self):
        self.bounds = []  # sorted boundaries: even positions open a tracked range, odd positions close it

    def addRange(self, left: int, right: int) -> None:
        i, j = bisect_left(self.bounds, left), bisect_right(self.bounds, right)
        # an even position means "outside a range here": the new boundary is needed
        self.bounds[i:j] = [left] * (i % 2 == 0) + [right] * (j % 2 == 0)

    def queryRange(self, left: int, right: int) -> bool:
        i, j = bisect_right(self.bounds, left), bisect_left(self.bounds, right)
        return i == j and i % 2 == 1  # no boundary strictly inside, and we are inside a range

    def removeRange(self, left: int, right: int) -> None:
        i, j = bisect_left(self.bounds, left), bisect_right(self.bounds, right)
        # an odd position means "inside a range here": the cut needs a boundary
        self.bounds[i:j] = [left] * (i % 2 == 1) + [right] * (j % 2 == 1)

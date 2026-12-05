class RangeFreqQuery:
    def __init__(self, arr: List[int]):
        self.positions = defaultdict(list)  # value -> its indexes, in order
        for i, x in enumerate(arr):
            self.positions[x].append(i)

    def query(self, left: int, right: int, value: int) -> int:
        p = self.positions.get(value, [])
        return bisect_right(p, right) - bisect_left(p, left)  # indexes in [left, right]

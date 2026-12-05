class CountIntervals:
    def __init__(self):
        self.starts = []  # sorted, never overlapping
        self.ends = []
        self.total = 0

    def add(self, left: int, right: int) -> None:
        i = bisect_left(self.ends, left)  # the first interval that ends at or after left
        j = bisect_right(self.starts, right)  # intervals before j start at or before right
        if i < j:  # intervals i..j-1 overlap the new one: swallow them
            left = min(left, self.starts[i])
            right = max(right, self.ends[j - 1])
            self.total -= sum(self.ends[k] - self.starts[k] + 1 for k in range(i, j))
        self.starts[i:j] = [left]
        self.ends[i:j] = [right]
        self.total += right - left + 1

    def count(self) -> int:
        return self.total

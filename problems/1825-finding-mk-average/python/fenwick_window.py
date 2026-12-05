class MKAverage:
    MAX = 100_001  # values are at most 10^5

    def __init__(self, m: int, k: int):
        self.m, self.k = m, k
        self.window = deque()
        self.cnt = [0] * (self.MAX + 1)  # Fenwick tree: how many of each value are in the window
        self.sum = [0] * (self.MAX + 1)  # Fenwick tree: their total

    def _update(self, value: int, delta: int) -> None:
        i = value
        while i <= self.MAX:
            self.cnt[i] += delta
            self.sum[i] += delta * value
            i += i & -i

    def _smallest_sum(self, t: int) -> int:
        """Sum of the t smallest numbers in the window."""
        pos = taken = total = 0
        step = 1 << self.MAX.bit_length()
        while step:  # walk down the tree
            nxt = pos + step
            if nxt <= self.MAX and taken + self.cnt[nxt] < t:  # all values up to `nxt` fit
                pos = nxt
                taken += self.cnt[nxt]
                total += self.sum[nxt]
            step >>= 1
        return total + (t - taken) * (pos + 1)  # the rest are copies of the next value, pos + 1

    def addElement(self, num: int) -> None:
        self.window.append(num)
        self._update(num, 1)
        if len(self.window) > self.m:
            self._update(self.window.popleft(), -1)  # keep only the last m numbers

    def calculateMKAverage(self) -> int:
        if len(self.window) < self.m:
            return -1
        middle = self._smallest_sum(self.m - self.k) - self._smallest_sum(self.k)  # drop k smallest and k largest
        return middle // (self.m - 2 * self.k)

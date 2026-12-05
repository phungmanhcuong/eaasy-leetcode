class BookMyShow:
    def __init__(self, n: int, m: int):
        self.n, self.m = n, m
        self.max_free = [0] * (4 * n)  # the most free seats in one row of the range
        self.sum_free = [0] * (4 * n)  # free seats in the whole range
        self.free = [m] * n
        self.first_open = 0  # rows before this one are full
        self._build(1, 0, n - 1)

    def _build(self, node, lo, hi):
        if lo == hi:
            self.max_free[node] = self.sum_free[node] = self.m
            return
        mid = (lo + hi) // 2
        self._build(2 * node, lo, mid)
        self._build(2 * node + 1, mid + 1, hi)
        self._pull(node)

    def _pull(self, node):
        self.max_free[node] = max(self.max_free[2 * node], self.max_free[2 * node + 1])
        self.sum_free[node] = self.sum_free[2 * node] + self.sum_free[2 * node + 1]

    def _set(self, node, lo, hi, row, value):
        if lo == hi:
            self.max_free[node] = self.sum_free[node] = value
            return
        mid = (lo + hi) // 2
        if row <= mid:
            self._set(2 * node, lo, mid, row, value)
        else:
            self._set(2 * node + 1, mid + 1, hi, row, value)
        self._pull(node)

    def _sum(self, node, lo, hi, last):
        """Free seats in rows 0..last."""
        if lo > last:
            return 0
        if hi <= last:
            return self.sum_free[node]
        mid = (lo + hi) // 2
        return self._sum(2 * node, lo, mid, last) + self._sum(2 * node + 1, mid + 1, hi, last)

    def _first_fit(self, node, lo, hi, k, max_row):
        """The first row <= max_row with at least k free seats, or -1."""
        if lo > max_row or self.max_free[node] < k:
            return -1  # no row here is good enough
        if lo == hi:
            return lo
        mid = (lo + hi) // 2
        found = self._first_fit(2 * node, lo, mid, k, max_row)  # prefer the earlier row
        return found if found >= 0 else self._first_fit(2 * node + 1, mid + 1, hi, k, max_row)

    def gather(self, k: int, maxRow: int) -> List[int]:
        row = self._first_fit(1, 0, self.n - 1, k, maxRow)
        if row < 0:
            return []
        seat = self.m - self.free[row]  # seats are taken from the left
        self.free[row] -= k
        self._set(1, 0, self.n - 1, row, self.free[row])
        return [row, seat]

    def scatter(self, k: int, maxRow: int) -> bool:
        if self._sum(1, 0, self.n - 1, maxRow) < k:
            return False  # not enough free seats in rows 0..maxRow
        while k:  # fill rows from the earliest one that still has room
            row = self.first_open
            take = min(self.free[row], k)
            self.free[row] -= take
            k -= take
            self._set(1, 0, self.n - 1, row, self.free[row])
            if self.free[row] == 0:
                self.first_open += 1
        return True

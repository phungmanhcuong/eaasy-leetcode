class MajorityChecker:
    def __init__(self, arr: List[int]):
        self.n = len(arr)
        self.positions = defaultdict(list)  # value -> sorted indices
        for i, x in enumerate(arr):
            self.positions[x].append(i)
        size = 1
        while size < self.n:
            size *= 2
        self.size = size
        # iterative segment tree: tree[size + i] is the leaf of index i; each node holds the Boyer-Moore
        # (candidate, surplus) of its range
        self.tree = [(0, 0)] * (2 * size)
        for i, x in enumerate(arr):
            self.tree[size + i] = (x, 1)
        for node in range(size - 1, 0, -1):
            self.tree[node] = self._merge(self.tree[2 * node], self.tree[2 * node + 1])

    @staticmethod
    def _merge(a, b):
        """Combine two summaries: equal candidates add up, different ones cancel."""
        if a[0] == b[0]:
            return a[0], a[1] + b[1]
        if a[1] >= b[1]:
            return a[0], a[1] - b[1]
        return b[0], b[1] - a[1]

    def query(self, left: int, right: int, threshold: int) -> int:
        summary = (0, 0)
        lo, hi = left + self.size, right + self.size + 1
        while lo < hi:  # the O(log n) nodes that cover [left, right]
            if lo & 1:
                summary = self._merge(summary, self.tree[lo])
                lo += 1
            if hi & 1:
                hi -= 1
                summary = self._merge(summary, self.tree[hi])
            lo //= 2
            hi //= 2
        candidate = summary[0]
        where = self.positions.get(candidate, [])
        count = bisect_right(where, right) - bisect_left(where, left)  # occurrences inside [left, right]
        return candidate if count >= threshold else -1

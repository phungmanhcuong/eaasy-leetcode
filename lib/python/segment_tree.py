class SegmentTree:
    """Point set and range minimum in O(log n). Change `combine` and `empty` for sum, max, gcd, ..."""

    def __init__(self, nums):
        self.n = len(nums)
        self.empty = float("inf")
        self.t = [self.empty] * (2 * self.n)
        self.t[self.n:] = nums  # leaves sit at n .. 2n - 1
        for i in range(self.n - 1, 0, -1):
            self.t[i] = self.combine(self.t[2 * i], self.t[2 * i + 1])

    @staticmethod
    def combine(a, b):
        return min(a, b)

    def set(self, i: int, value) -> None:
        i += self.n
        self.t[i] = value
        while i > 1:
            i //= 2
            self.t[i] = self.combine(self.t[2 * i], self.t[2 * i + 1])

    def query(self, l: int, r: int):  # inclusive
        res = self.empty
        l += self.n
        r += self.n + 1
        while l < r:
            if l & 1:
                res = self.combine(res, self.t[l])
                l += 1
            if r & 1:
                r -= 1
                res = self.combine(res, self.t[r])
            l //= 2
            r //= 2
        return res

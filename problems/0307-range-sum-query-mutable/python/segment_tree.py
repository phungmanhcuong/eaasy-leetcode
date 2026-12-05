class NumArray:
    def __init__(self, nums: List[int]):
        self.n = n = len(nums)
        # leaves at tree[n : 2n]; tree[i] = tree[2i] + tree[2i + 1]
        self.tree = [0] * n + nums
        for i in range(n - 1, 0, -1):
            self.tree[i] = self.tree[2 * i] + self.tree[2 * i + 1]

    def update(self, index: int, val: int) -> None:
        i = index + self.n
        self.tree[i] = val
        i //= 2
        while i >= 1:  # recompute the ancestors
            self.tree[i] = self.tree[2 * i] + self.tree[2 * i + 1]
            i //= 2

    def sumRange(self, left: int, right: int) -> int:
        total = 0
        lo, hi = left + self.n, right + self.n + 1  # half-open range of leaves [lo, hi)
        while lo < hi:
            if lo & 1:
                total += self.tree[lo]  # lo is a right child: take it and step past it
                lo += 1
            if hi & 1:
                hi -= 1
                total += self.tree[hi]  # hi is a right child: its left sibling is the last node inside
            lo //= 2
            hi //= 2
        return total

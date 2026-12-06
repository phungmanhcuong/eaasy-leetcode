class PrefixSums:
    """Sum of any range nums[l..r] in O(1) after O(n) setup."""

    def __init__(self, nums):
        self.pre = [0]
        for x in nums:
            self.pre.append(self.pre[-1] + x)  # pre[i] = sum of the first i numbers

    def range_sum(self, l: int, r: int) -> int:  # inclusive
        return self.pre[r + 1] - self.pre[l]


def apply_range_adds(n: int, updates) -> list:
    """Difference array: each (l, r, v) adds v to positions l..r; returns the final array."""
    diff = [0] * (n + 1)
    for l, r, v in updates:
        diff[l] += v
        diff[r + 1] -= v  # stop adding after r
    out, run = [], 0
    for i in range(n):
        run += diff[i]
        out.append(run)
    return out

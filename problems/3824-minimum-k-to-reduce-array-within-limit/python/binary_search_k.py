class Solution:
    def minimumK(self, nums: List[int]) -> int:
        def ok(k: int) -> bool:
            return sum((x + k - 1) // k for x in nums) <= k * k  # subtractions of k until each x is at most 0

        lo, hi = 1, 100_000  # always enough: each number needs one operation and n <= k^2
        while lo < hi:
            k = (lo + hi) // 2
            if ok(k):
                hi = k
            else:
                lo = k + 1
        return lo

class Solution:
    def waysToSplit(self, nums: List[int]) -> int:
        n = len(nums)
        prefix = [0, *accumulate(nums)]  # non-decreasing: all numbers are >= 0
        total = prefix[n]
        ways = 0
        for i in range(1, n - 1):  # left part = nums[:i], sum prefix[i]
            left = prefix[i]
            if 3 * left > total:
                break  # the left part is already too big
            # the middle ends at j (exclusive), i < j < n:
            # middle >= left  -> prefix[j] >= 2 * left;  right >= middle -> prefix[j] <= (total + left) // 2
            lo = bisect_left(prefix, 2 * left, i + 1, n)
            hi = bisect_right(prefix, (total + left) // 2, i + 1, n)
            ways += max(0, hi - lo)
        return ways % 1_000_000_007

class Solution:
    def findBestValue(self, arr: List[int], target: int) -> int:
        def capped_sum(cap: int) -> int:
            return sum(min(x, cap) for x in arr)

        lo, hi = 0, max(arr)
        while lo < hi:  # smallest cap whose capped sum reaches the target
            mid = (lo + hi) // 2
            if capped_sum(mid) < target:
                lo = mid + 1
            else:
                hi = mid
        # the best is lo or lo - 1; on a tie the smaller cap wins
        if lo > 0 and target - capped_sum(lo - 1) <= capped_sum(lo) - target:
            return lo - 1
        return lo

class Solution:
    def countRangeSum(self, nums: List[int], lower: int, upper: int) -> int:
        prefix = list(accumulate(nums, initial=0))

        def sort(lo: int, hi: int) -> int:
            """Sorts prefix[lo:hi] and returns the number of pairs i < j in it with lower <= p[j] - p[i] <= upper."""
            if hi - lo <= 1:
                return 0
            mid = (lo + hi) // 2
            count = sort(lo, mid) + sort(mid, hi)
            # for each left value p, the right values in [p + lower, p + upper] form a window that only moves right
            start = end = mid
            for i in range(lo, mid):
                p = prefix[i]
                while start < hi and prefix[start] - p < lower:
                    start += 1
                while end < hi and prefix[end] - p <= upper:
                    end += 1
                count += end - start
            prefix[lo:hi] = sorted(prefix[lo:hi])  # two sorted runs: Timsort merges them in linear time
            return count

        return sort(0, len(prefix))

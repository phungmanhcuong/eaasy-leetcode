class Solution:
    def minDays(self, bloomDay: List[int], m: int, k: int) -> int:
        if m * k > len(bloomDay):
            return -1  # not enough flowers in total

        def bouquets(day: int) -> int:
            """How many bouquets of k neighbouring bloomed flowers can be made on `day`."""
            count = run = 0
            for d in bloomDay:
                run = run + 1 if d <= day else 0
                if run == k:
                    count += 1
                    run = 0  # these flowers are used up
            return count

        lo, hi = min(bloomDay), max(bloomDay)
        while lo < hi:  # find the first day that works
            mid = (lo + hi) // 2
            if bouquets(mid) >= m:
                hi = mid
            else:
                lo = mid + 1
        return lo

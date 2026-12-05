class Solution:
    def maximumTastiness(self, price: List[int], k: int) -> int:
        p = sorted(price)

        def can_pick(gap: int) -> bool:
            picked, last = 1, p[0]  # start with the cheapest
            for x in p:
                if x - last >= gap:
                    picked, last = picked + 1, x  # the next price far enough away
            return picked >= k

        lo, hi = 0, p[-1] - p[0]
        while lo < hi:  # the largest gap that still lets us pick k candies
            mid = (lo + hi + 1) // 2
            if can_pick(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

class Solution:
    def maxDistance(self, position: List[int], m: int) -> int:
        p = sorted(position)

        def fits(gap: int) -> bool:
            """Place balls from the left, each as soon as it is at least `gap` after the previous one."""
            placed, last = 1, p[0]
            for x in p:
                if x - last >= gap:
                    placed += 1
                    last = x
            return placed >= m

        lo, hi = 1, p[-1] - p[0]  # the largest smallest-gap that still fits m balls
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if fits(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

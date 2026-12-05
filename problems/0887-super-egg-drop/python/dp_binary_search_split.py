class Solution:
    def superEggDrop(self, k: int, n: int) -> int:
        @cache
        def drops(eggs: int, floors: int) -> int:
            """Fewest moves that are certain to suffice with `eggs` eggs and `floors` floors."""
            if floors == 0:
                return 0
            if eggs == 1:
                return floors  # no risk can be taken: try every floor from the bottom
            # dropping from floor x: breaks -> drops(eggs - 1, x - 1), grows with x;
            #                        survives -> drops(eggs, floors - x), shrinks with x: find the crossing
            lo, hi = 1, floors
            while lo < hi:
                mid = (lo + hi) // 2
                if drops(eggs - 1, mid - 1) < drops(eggs, floors - mid):
                    lo = mid + 1
                else:
                    hi = mid
            best = 1 + max(drops(eggs - 1, lo - 1), drops(eggs, floors - lo))
            if lo > 1:  # the crossing may be better just to the left
                best = min(best, 1 + max(drops(eggs - 1, lo - 2), drops(eggs, floors - lo + 1)))
            return best

        return drops(k, n)

class Solution:
    def maxScore(self, points: List[int], m: int) -> int:
        n = len(points)

        def enough(x: int) -> bool:
            """Can every index reach a score of at least x within m moves?"""
            moves = extra = 0  # extra: visits this index already got from bouncing at the previous one
            for i, p in enumerate(points):
                need = -(-x // p) - extra  # visits still missing
                if i == n - 1 and need <= 0:
                    break  # no need to step onto the last index
                moves += 1  # step onto index i
                need -= 1
                if need > 0:
                    moves += 2 * need  # bounce: i -> i + 1 -> i, once per missing visit
                    extra = need
                else:
                    extra = 0
                if moves > m:
                    return False
            return True

        lo, hi = 0, (m + 1) // 2 * points[0]  # index 0 can get at most (m + 1) / 2 visits
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if enough(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

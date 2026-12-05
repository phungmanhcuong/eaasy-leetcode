class Solution:
    def maxDistance(self, side: int, points: List[List[int]], k: int) -> int:
        def position(x: int, y: int) -> int:
            """Where (x, y) is when walking the border: up the left, along the top, down the right, back along the bottom."""
            if x == 0:
                return y
            if y == side:
                return side + x
            if x == side:
                return 3 * side - y
            return 4 * side - x

        pos = sorted(position(x, y) for x, y in points)
        n, perimeter = len(pos), 4 * side

        def fits(d: int) -> bool:
            for start in range(n):
                limit = pos[start] + perimeter - d  # the last point must be d before coming back around
                cur, taken = start, 1
                while taken < k:
                    nxt = bisect_left(pos, pos[cur] + d)
                    if nxt == n or pos[nxt] > limit:
                        break
                    cur, taken = nxt, taken + 1
                if taken == k:
                    return True
            return False

        lo, hi = 0, side  # k >= 4, so the answer is at most the side length
        while lo < hi:
            mid = (lo + hi + 1) // 2
            if fits(mid):
                lo = mid
            else:
                hi = mid - 1
        return lo

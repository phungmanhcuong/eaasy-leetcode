class Solution:
    def minAreaFreeRect(self, points: List[List[int]]) -> float:
        present = {(x, y) for x, y in points}
        best = inf  # the area of a lattice rectangle is an integer: |cross product|
        for ox, oy in points:
            for (jx, jy), (kx, ky) in combinations(points, 2):
                ax, ay = jx - ox, jy - oy
                bx, by = kx - ox, ky - oy
                if (ax, ay) == (0, 0) or (bx, by) == (0, 0) or ax * bx + ay * by != 0:
                    continue  # no right angle at corner (ox, oy)
                if (jx + bx, jy + by) in present:  # the fourth corner completes the parallelogram
                    best = min(best, abs(ax * by - ay * bx))
        return 0.0 if best == inf else float(best)

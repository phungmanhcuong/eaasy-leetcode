class Solution:
    def maxPoints(self, points: List[List[int]]) -> int:
        n = len(points)
        best = min(n, 2)  # any two points lie on a line
        for i in range(n):
            count = defaultdict(int)  # reduced direction from point i -> number of points
            for j in range(i + 1, n):
                dx = points[j][0] - points[i][0]
                dy = points[j][1] - points[i][1]
                g = gcd(dx, dy)  # math.gcd is non-negative
                dx //= g
                dy //= g
                if dx < 0 or (dx == 0 and dy < 0):  # (dx, dy) and (-dx, -dy) are the same line
                    dx, dy = -dx, -dy
                count[(dx, dy)] += 1
                best = max(best, count[(dx, dy)] + 1)  # + 1 for point i itself
        return best

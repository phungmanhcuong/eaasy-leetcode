class Solution:
    def countTrapezoids(self, points: List[List[int]]) -> int:
        by_slope, by_line, by_mid, by_mid_slope = Counter(), Counter(), Counter(), Counter()
        for i, (x1, y1) in enumerate(points):
            for x2, y2 in points[i + 1:]:
                dx, dy = x2 - x1, y2 - y1
                g = gcd(dx, dy)
                dx, dy = dx // g, dy // g
                if dx < 0 or (dx == 0 and dy < 0):  # one sign for each direction
                    dx, dy = -dx, -dy
                slope = (dx, dy)
                mid = (x1 + x2, y1 + y2)
                by_slope[slope] += 1
                by_line[(slope, dy * x1 - dx * y1)] += 1  # the same for every point of the line
                by_mid[mid] += 1
                by_mid_slope[(mid, slope)] += 1

        def pairs(counter) -> int:
            return sum(c * (c - 1) // 2 for c in counter.values())

        parallel = pairs(by_slope) - pairs(by_line)  # two parallel sides on different lines
        parallelograms = pairs(by_mid) - pairs(by_mid_slope)  # diagonals cross at their midpoint
        return parallel - parallelograms  # a parallelogram was counted twice above

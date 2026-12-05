class Solution:
    def maxPathLength(self, coordinates: List[List[int]], k: int) -> int:
        x0, y0 = coordinates[k]

        def lis(pts) -> int:
            """Longest chain with x and y both strictly increasing."""
            tails = []
            # sort by x; for equal x put bigger y first so two points with the same x are never both chosen
            for _, y in sorted(pts, key=lambda p: (p[0], -p[1])):
                i = bisect_left(tails, y)
                if i == len(tails):
                    tails.append(y)
                else:
                    tails[i] = y
            return len(tails)

        below = [c for c in coordinates if c[0] < x0 and c[1] < y0]
        above = [c for c in coordinates if c[0] > x0 and c[1] > y0]
        return lis(below) + 1 + lis(above)

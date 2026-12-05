class Solution:
    def rectangleArea(self, rectangles: List[List[int]]) -> int:
        xs = sorted({x for x1, _, x2, _ in rectangles for x in (x1, x2)})
        ys = sorted({y for _, y1, _, y2 in rectangles for y in (y1, y2)})
        xi = {x: i for i, x in enumerate(xs)}
        yi = {y: i for i, y in enumerate(ys)}
        # cell (i, j) stands for [xs[i], xs[i + 1]) x [ys[j], ys[j + 1])
        covered = [[False] * len(ys) for _ in xs]
        for x1, y1, x2, y2 in rectangles:
            for i in range(xi[x1], xi[x2]):
                row = covered[i]
                for j in range(yi[y1], yi[y2]):
                    row[j] = True
        area = 0
        for i in range(len(xs) - 1):
            width = xs[i + 1] - xs[i]
            for j in range(len(ys) - 1):
                if covered[i][j]:
                    area += width * (ys[j + 1] - ys[j])
        return area % 1_000_000_007

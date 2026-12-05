class Solution:
    def separateSquares(self, squares: List[List[int]]) -> float:
        xs = sorted({v for x, _, l in squares for v in (x, x + l)})
        where = {x: i for i, x in enumerate(xs)}
        m = len(xs)
        events = sorted([(y, x, x + l, 1) for x, y, l in squares] + [(y + l, x, x + l, -1) for x, y, l in squares])

        def sweep(half: float) -> float:
            """With half < 0: the union area. Otherwise: the y where the area below reaches half."""
            cover = [0] * (4 * m)
            length = [0.0] * (4 * m)

            def update(node: int, l: int, r: int, a: int, b: int, d: int) -> None:
                if b <= l or r <= a:
                    return
                if a <= l and r <= b:
                    cover[node] += d
                else:
                    mid = (l + r) // 2
                    update(2 * node, l, mid, a, b, d)
                    update(2 * node + 1, mid, r, a, b, d)
                if cover[node] > 0:
                    length[node] = xs[r] - xs[l]  # fully covered
                elif r - l == 1:
                    length[node] = 0
                else:
                    length[node] = length[2 * node] + length[2 * node + 1]

            area, prev_y = 0.0, events[0][0]
            for y, x1, x2, d in events:
                width = length[1]  # covered width in the strip [prev_y, y]
                strip = width * (y - prev_y)
                if half >= 0 and width > 0 and area + strip >= half:
                    return prev_y + (half - area) / width  # the line is inside this strip
                area += strip
                prev_y = y
                update(1, 0, m - 1, where[x1], where[x2], d)
            return prev_y if half >= 0 else area

        return sweep(sweep(-1) / 2)

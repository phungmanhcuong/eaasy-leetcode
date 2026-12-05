def run(args):
    """args: [rectangles]. "uniform" when every picked point lies in a rectangle and every rectangle is hit in
    proportion to its number of integer points; with at most 16 points in total, every single point is checked."""
    rects = [list(r) for r in args[0]]
    points = [(x2 - x1 + 1) * (y2 - y1 + 1) for x1, y1, x2, y2 in rects]
    total = sum(points)
    sol = Solution([list(r) for r in rects])
    per_point = total <= 16
    n = 10000 * total if per_point else 120000
    hits = [0] * len(rects)
    point_hits = Counter()
    for _ in range(n):
        x, y = sol.pick()
        owner = -1
        for i, (x1, y1, x2, y2) in enumerate(rects):
            if x1 <= x <= x2 and y1 <= y <= y2:
                owner = i
        if owner < 0:
            return f"pick returned a point outside every rectangle: {[x, y]}"
        hits[owner] += 1
        if per_point:
            point_hits[(x, y)] += 1
    for i, h in enumerate(hits):
        expected = n * points[i] / total
        if not expected * 0.93 <= h <= expected * 1.07:
            return f"not proportional: rectangle {i} hit {h} times, expected about {int(expected)}"
    if per_point:
        if len(point_hits) != total:
            return f"only {len(point_hits)} of {total} points were ever picked"
        for c in point_hits.values():
            if not 9300 <= c <= 10700:
                return f"not uniform: a point was picked {c} times, expected about 10000"
    return "uniform"

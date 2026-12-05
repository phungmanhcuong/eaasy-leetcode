def run(args):
    """args: [radius, x_center, y_center]. Draws 40,000 points; "uniform" when all are inside the circle, a quarter
    of them lies within half the radius (area argument), and the four quadrants are equally populated."""
    r, cx, cy = args
    sol = Solution(r, cx, cy)
    n = 40000
    inner = 0
    quadrant = [0, 0, 0, 0]
    for _ in range(n):
        p = sol.randPoint()
        if len(p) != 2:
            return "randPoint must return two coordinates"
        dx, dy = p[0] - cx, p[1] - cy
        d2 = dx * dx + dy * dy
        if d2 > r * r * (1 + 1e-9):
            return "a point outside the circle was returned"
        if d2 <= r * r / 4:
            inner += 1
        quadrant[(0 if dx >= 0 else 1) + (0 if dy >= 0 else 2)] += 1
    if abs(inner / n - 0.25) > 0.02:
        return f"not uniform: share of points within half the radius is {inner / n}, expected 0.25"
    for q in quadrant:
        if abs(q / n - 0.25) > 0.02:
            return f"not uniform: a quadrant holds a share of {q / n}"
    return "uniform"

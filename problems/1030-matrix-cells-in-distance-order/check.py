def check(args, expected, actual):
    """Every cell exactly once, in non-decreasing Manhattan distance from the centre."""
    rows, cols, r0, c0 = args
    if not isinstance(actual, list) or len(actual) != rows * cols:
        return False
    cells = [tuple(cell) for cell in actual]
    if set(cells) != {(r, c) for r in range(rows) for c in range(cols)}:
        return False
    distances = [abs(r - r0) + abs(c - c0) for r, c in cells]
    return distances == sorted(distances)

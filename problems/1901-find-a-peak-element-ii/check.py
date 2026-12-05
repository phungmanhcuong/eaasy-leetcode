def check(args, expected, actual):
    """Any cell bigger than its up, down, left and right neighbours (outside counts as -1)."""
    mat = args[0]
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    r, c = actual
    m, n = len(mat), len(mat[0])
    if not (0 <= r < m and 0 <= c < n):
        return False
    v = mat[r][c]
    for y, x in ((r - 1, c), (r + 1, c), (r, c - 1), (r, c + 1)):
        if 0 <= y < m and 0 <= x < n and mat[y][x] >= v:
            return False
    return True

def check(args, expected, actual):
    """[] exactly when impossible; otherwise a sorted list of rows where every column sum is at most half the rows."""
    grid = args[0]
    if expected == []:
        return actual == []
    if not isinstance(actual, list) or not actual or actual != sorted(set(actual)):
        return False
    if not all(0 <= r < len(grid) for r in actual):
        return False
    k = len(actual)
    return all(sum(grid[r][c] for r in actual) <= k // 2 for c in range(len(grid[0])))

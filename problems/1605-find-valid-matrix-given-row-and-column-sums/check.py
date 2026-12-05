def check(args, expected, actual):
    """Any matrix of non-negative integers with exactly these row sums and column sums."""
    rows, cols = args
    if not isinstance(actual, list) or len(actual) != len(rows):
        return False
    if any(not isinstance(r, list) or len(r) != len(cols) for r in actual):
        return False
    if any(v < 0 for r in actual for v in r):
        return False
    return [sum(r) for r in actual] == rows and [sum(c) for c in zip(*actual)] == cols

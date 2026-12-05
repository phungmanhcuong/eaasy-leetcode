def check(args, expected, actual):
    """One flower type from 1..4 per garden; gardens joined by a path get different types."""
    n, paths = args
    if not isinstance(actual, list) or len(actual) != n:
        return False
    if any(not isinstance(f, int) or not 1 <= f <= 4 for f in actual):
        return False
    return all(actual[a - 1] != actual[b - 1] for a, b in paths)

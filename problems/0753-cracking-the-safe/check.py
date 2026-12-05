def check(args, expected, actual):
    """Any string of the minimum length k^n + n - 1 that contains every n-digit password over 0..k-1."""
    n, k = args
    if not isinstance(actual, str) or len(actual) != k ** n + n - 1:
        return False
    if any(c not in "0123456789"[:k] for c in actual):
        return False
    return len({actual[i:i + n] for i in range(len(actual) - n + 1)}) == k ** n

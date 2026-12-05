def check(args, expected, actual):
    """Any permutation of 1..n whose neighbouring differences take exactly k distinct values."""
    n, k = args
    if sorted(actual) != list(range(1, n + 1)):
        return False
    return len({abs(a - b) for a, b in zip(actual, actual[1:])}) == k

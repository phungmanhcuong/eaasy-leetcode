def check(args, expected, actual):
    n, k = args
    if not isinstance(actual, list) or len(actual) != k or any(f < 1 for f in actual):
        return False
    prod = 1
    for f in actual:
        prod *= f
    return prod == n and max(actual) - min(actual) == max(expected) - min(expected)

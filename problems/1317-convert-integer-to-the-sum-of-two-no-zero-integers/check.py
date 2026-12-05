def check(args, expected, actual):
    """Any two positive integers without a zero digit that add up to n."""
    n = args[0]
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    a, b = actual
    return a > 0 and b > 0 and a + b == n and "0" not in str(a) and "0" not in str(b)

def check(args, expected, actual):
    """Any valid Gray code is accepted: starts at 0, each of 0..2^n-1 once, neighbours (cyclically) differ in one bit."""
    n = args[0]
    size = 1 << n
    if not isinstance(actual, list) or len(actual) != size or actual[0] != 0:
        return False
    if sorted(actual) != list(range(size)):
        return False
    return all(bin(actual[i] ^ actual[(i + 1) % size]).count("1") == 1 for i in range(size)) or n == 0

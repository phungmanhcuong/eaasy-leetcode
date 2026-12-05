def check(args, expected, actual):
    """A permutation of 0..2^n - 1 starting with start, consecutive (and last-first) differing in one bit."""
    n, start = args
    size = 1 << n
    if not isinstance(actual, list) or sorted(actual) != list(range(size)) or actual[0] != start:
        return False
    return all(bin(actual[i] ^ actual[(i + 1) % size]).count("1") == 1 for i in range(size))

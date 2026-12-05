def check(args, expected, actual):
    """Two lists of distinct values; the order inside each list does not matter."""
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    return all(sorted(a) == sorted(e) and len(set(a)) == len(a) for a, e in zip(actual, expected))

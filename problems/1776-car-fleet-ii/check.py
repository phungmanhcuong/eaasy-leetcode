def check(args, expected, actual):
    """Collision times, compared one by one with a small tolerance (-1 means never)."""
    if not isinstance(actual, list) or len(actual) != len(expected):
        return False
    return all(abs(float(a) - float(e)) <= 1e-5 for a, e in zip(actual, expected))

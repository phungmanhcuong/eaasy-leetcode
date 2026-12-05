def check(args, expected, actual):
    """Any largest subset is right: same size as the reference, taken from the input, pairwise divisible."""
    if len(actual) != len(expected) or len(set(actual)) != len(actual):
        return False
    if not set(actual) <= set(args[0]):
        return False
    ordered = sorted(actual)
    return all(ordered[i + 1] % ordered[i] == 0 for i in range(len(ordered) - 1))

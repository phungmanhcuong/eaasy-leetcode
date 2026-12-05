def check(args, expected, actual):
    """Any string of n lowercase letters in which every letter occurs an odd number of times."""
    n = args[0]
    if not isinstance(actual, str) or len(actual) != n or not actual.islower() or not actual.isalpha():
        return False
    return all(actual.count(c) % 2 == 1 for c in set(actual))

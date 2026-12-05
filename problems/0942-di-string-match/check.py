def check(args, expected, actual):
    """Any permutation of 0..n that rises at every I and falls at every D."""
    s = args[0]
    if not isinstance(actual, list) or sorted(actual) != list(range(len(s) + 1)):
        return False
    return all((actual[i] < actual[i + 1]) == (c == "I") for i, c in enumerate(s))

def check(args, expected, actual):
    return isinstance(actual, str) and sorted(actual) == sorted(expected)

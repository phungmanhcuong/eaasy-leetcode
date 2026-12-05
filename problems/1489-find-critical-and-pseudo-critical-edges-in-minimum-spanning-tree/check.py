def check(args, expected, actual):
    """Both lists must hold the right edges; their order does not matter."""
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    return sorted(actual[0]) == sorted(expected[0]) and sorted(actual[1]) == sorted(expected[1])

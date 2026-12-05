def check(args, expected, actual):
    """Different positive even numbers adding up to finalSum, and as many as the expected answer has."""
    s = args[0]
    if not isinstance(actual, list) or len(actual) != len(expected):
        return False
    if not expected:
        return actual == []
    return sum(actual) == s and len(set(actual)) == len(actual) and all(x > 0 and x % 2 == 0 for x in actual)

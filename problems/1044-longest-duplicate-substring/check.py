def check(args, expected, actual):
    """Any substring of the same length as the sample answer that occurs at least twice (overlaps allowed)."""
    s = args[0]
    if not isinstance(actual, str) or len(actual) != len(expected):
        return False
    if actual == "":
        return True
    first = s.find(actual)
    return first >= 0 and s.find(actual, first + 1) >= 0

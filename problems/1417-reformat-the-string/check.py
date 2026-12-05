def check(args, expected, actual):
    """Empty exactly when impossible; otherwise a rearrangement where letters and digits alternate."""
    s = args[0]
    if expected == "":
        return actual == ""
    if not isinstance(actual, str) or sorted(actual) != sorted(s):
        return False
    return all(a.isdigit() != b.isdigit() for a, b in zip(actual, actual[1:]))

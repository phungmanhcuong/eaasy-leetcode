def check(args, expected, actual):
    """Any string with exactly a letters 'a' and b letters 'b' that contains neither 'aaa' nor 'bbb'."""
    a, b = args
    if not isinstance(actual, str) or set(actual) - {"a", "b"}:
        return False
    if actual.count("a") != a or actual.count("b") != b:
        return False
    return "aaa" not in actual and "bbb" not in actual

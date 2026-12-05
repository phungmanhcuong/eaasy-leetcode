def check(args, expected, actual):
    """Any happy string (no three equal letters in a row, letter limits respected) as long as the sample."""
    a, b, c = args
    if not isinstance(actual, str) or len(actual) != len(expected):
        return False
    if set(actual) - set("abc"):
        return False
    if actual.count("a") > a or actual.count("b") > b or actual.count("c") > c:
        return False
    return "aaa" not in actual and "bbb" not in actual and "ccc" not in actual

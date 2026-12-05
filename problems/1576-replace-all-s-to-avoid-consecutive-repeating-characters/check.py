def check(args, expected, actual):
    """Every '?' replaced by a lowercase letter, other letters unchanged, no two equal neighbours."""
    s = args[0]
    if not isinstance(actual, str) or len(actual) != len(s):
        return False
    for a, b in zip(s, actual):
        if (a != "?" and a != b) or not ("a" <= b <= "z"):
            return False
    return all(x != y for x, y in zip(actual, actual[1:]))

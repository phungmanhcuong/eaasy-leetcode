def check(args, expected, actual):
    """Any order that uses every number once and has exactly the given neighbour pairs (either direction)."""
    pairs = args[0]
    if not isinstance(actual, list) or len(actual) != len(pairs) + 1:
        return False
    if sorted(actual) != sorted(expected):
        return False
    want = sorted(tuple(sorted(p)) for p in pairs)
    got = sorted(tuple(sorted(p)) for p in zip(actual, actual[1:]))
    return want == got

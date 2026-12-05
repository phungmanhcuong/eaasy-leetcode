def check(args, expected, actual):
    """Any string that contains every word and is as short as the sample answer."""
    words = args[0]
    if not isinstance(actual, str) or len(actual) != len(expected):
        return False
    return all(w in actual for w in words)

def check(args, expected, actual):
    """Any n distinct integers that add up to zero."""
    n = args[0]
    return isinstance(actual, list) and len(actual) == n and len(set(actual)) == n and sum(actual) == 0

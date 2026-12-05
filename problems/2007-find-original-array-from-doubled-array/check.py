def check(args, expected, actual):
    """[] exactly when impossible; otherwise any original whose values and doubles make up `changed`."""
    changed = args[0]
    if not isinstance(actual, list):
        return False
    if expected == []:
        return actual == []
    return sorted(actual + [2 * x for x in actual]) == sorted(changed)

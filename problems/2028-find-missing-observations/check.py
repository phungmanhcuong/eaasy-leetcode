def check(args, expected, actual):
    """[] exactly when impossible; otherwise n dice values (1-6) giving the required mean."""
    rolls, mean, n = args
    if expected == []:
        return actual == []
    return (isinstance(actual, list) and len(actual) == n and all(1 <= v <= 6 for v in actual)
            and sum(rolls) + sum(actual) == mean * (len(rolls) + n))

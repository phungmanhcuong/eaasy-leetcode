def check(args, expected, actual):
    """Any pair [a, b] with a from Alice and b from Bob whose exchange equalises the totals."""
    alice, bob = args
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    a, b = actual
    if a not in alice or b not in bob:
        return False
    return sum(alice) - a + b == sum(bob) - b + a

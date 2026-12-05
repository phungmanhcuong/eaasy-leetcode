def check(args, expected, actual):
    """A permutation of 1..n in which no element is the average of one before it and one after it."""
    n = args[0]
    if not isinstance(actual, list) or sorted(actual) != list(range(1, n + 1)):
        return False
    position = {v: i for i, v in enumerate(actual)}
    for i in range(n):
        for j in range(i + 2, n):
            total = actual[i] + actual[j]
            if total % 2 == 0 and i < position[total // 2] < j:
                return False
    return True

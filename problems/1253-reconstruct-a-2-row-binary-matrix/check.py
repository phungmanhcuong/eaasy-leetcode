def check(args, expected, actual):
    """[] when impossible; otherwise any 0/1 matrix of two rows with the given row and column sums."""
    upper, lower, colsum = args
    if not isinstance(actual, list):
        return False
    if not expected:
        return actual == []
    if len(actual) != 2 or any(len(row) != len(colsum) for row in actual):
        return False
    if any(v not in (0, 1) for row in actual for v in row):
        return False
    if sum(actual[0]) != upper or sum(actual[1]) != lower:
        return False
    return all(actual[0][i] + actual[1][i] == colsum[i] for i in range(len(colsum)))

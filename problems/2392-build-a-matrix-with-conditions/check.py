def check(args, expected, actual):
    """[] exactly when impossible; otherwise any k x k grid with each of 1..k once that obeys every rule."""
    k, rows, cols = args
    if expected == []:
        return actual == []
    if not isinstance(actual, list) or len(actual) != k or any(len(r) != k for r in actual):
        return False
    where = {}
    for r in range(k):
        for c in range(k):
            v = actual[r][c]
            if v:
                if v in where or not 1 <= v <= k:
                    return False
                where[v] = (r, c)
    if len(where) != k:
        return False
    return all(where[a][0] < where[b][0] for a, b in rows) and all(where[a][1] < where[b][1] for a, b in cols)

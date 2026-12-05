def check(args, expected, actual):
    n = args[0]
    if not expected:
        return actual == []
    if not isinstance(actual, list) or len(actual) != n * (n - 1):
        return False
    seen = set()
    prev = None
    for match in actual:
        if len(match) != 2:
            return False
        a, b = match
        if a == b or not (0 <= a < n and 0 <= b < n) or (a, b) in seen:
            return False
        if prev is not None and ({a, b} & set(prev)):
            return False  # a team played on two days in a row
        seen.add((a, b))
        prev = (a, b)
    return True

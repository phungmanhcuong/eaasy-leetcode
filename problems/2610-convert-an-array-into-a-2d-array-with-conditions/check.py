def check(args, expected, actual):
    """Rows with distinct values, as few rows as possible, holding exactly the input numbers."""
    nums = args[0]
    if not isinstance(actual, list) or len(actual) != len(expected):
        return False
    if any(len(set(row)) != len(row) for row in actual):
        return False
    return sorted(x for row in actual for x in row) == sorted(nums)

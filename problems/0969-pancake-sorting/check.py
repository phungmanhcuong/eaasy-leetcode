def check(args, expected, actual):
    """Any sequence of at most 10 * n prefix reversals that sorts the array."""
    arr = list(args[0])
    n = len(arr)
    if not isinstance(actual, list) or len(actual) > 10 * n:
        return False
    for k in actual:
        if not isinstance(k, int) or not 1 <= k <= n:
            return False
        arr[:k] = arr[:k][::-1]
    return arr == sorted(arr)

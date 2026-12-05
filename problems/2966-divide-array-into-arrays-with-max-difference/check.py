def check(args, expected, actual):
    """[] exactly when impossible; otherwise groups of 3 that use every number once, each spanning at most k."""
    from collections import Counter

    nums, k = args
    if expected == []:
        return actual == []
    if not isinstance(actual, list) or any(len(g) != 3 for g in actual):
        return False
    if Counter(v for g in actual for v in g) != Counter(nums):
        return False
    return all(max(g) - min(g) <= k for g in actual)

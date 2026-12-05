def check(args, expected, actual):
    """Any array of length n whose subset sums are exactly the given multiset."""
    n, sums = args
    if not isinstance(actual, list) or len(actual) != n:
        return False
    all_sums = [0]
    for x in actual:
        all_sums += [s + x for s in all_sums]
    return sorted(all_sums) == sorted(sums)

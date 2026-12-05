def check(args, expected, actual):
    """Empty exactly when impossible; otherwise a valid plan: -1 on rain days, a lake on dry days, no flood."""
    rains = args[0]
    if expected == []:
        return actual == []
    if not isinstance(actual, list) or len(actual) != len(rains):
        return False
    full = set()
    for r, a in zip(rains, actual):
        if r > 0:
            if a != -1 or r in full:
                return False  # a rain day must be -1, and the lake must not already be full
            full.add(r)
        else:
            if not isinstance(a, int) or a < 1:
                return False  # a dry day must name some lake (drying an empty lake is allowed)
            full.discard(a)
    return True

def first_true(lo: int, hi: int, ok) -> int:
    """Smallest x in [lo, hi] with ok(x) True, or hi + 1 if none.

    ok must be monotone: False ... False True ... True.
    """
    while lo <= hi:
        mid = (lo + hi) // 2
        if ok(mid):
            hi = mid - 1  # mid works: the answer is mid or smaller
        else:
            lo = mid + 1  # mid fails: the answer is bigger
    return lo

def check(args, expected, actual):
    """[] when impossible; otherwise any sequence of at most 10 * len(target) stamps that produces target."""
    stamp, target = args
    if not isinstance(actual, list):
        return False
    if not expected:
        return actual == []
    if not actual or len(actual) > 10 * len(target):
        return False
    s = ["?"] * len(target)
    for i in actual:
        if not isinstance(i, int) or i < 0 or i + len(stamp) > len(target):
            return False
        s[i : i + len(stamp)] = stamp
    return "".join(s) == target

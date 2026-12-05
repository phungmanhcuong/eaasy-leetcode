def check(args, expected, actual):
    """Every person exactly once, each group as large as every member's required size."""
    sizes = args[0]
    if not isinstance(actual, list):
        return False
    seen = []
    for group in actual:
        if not isinstance(group, list) or not group:
            return False
        if any(not isinstance(p, int) or not 0 <= p < len(sizes) or sizes[p] != len(group) for p in group):
            return False
        seen.extend(group)
    return sorted(seen) == list(range(len(sizes)))

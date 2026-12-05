def check(args, expected, actual):
    """[] when impossible; otherwise any order with every group contiguous and every prerequisite earlier."""
    n, m, group, before = args
    if not isinstance(actual, list):
        return False
    if not expected:
        return actual == []
    if sorted(actual) != list(range(n)):
        return False
    position = {item: i for i, item in enumerate(actual)}
    for item in range(n):
        if any(position[b] >= position[item] for b in before[item]):
            return False
    members = {}
    for item in range(n):
        if group[item] >= 0:
            members.setdefault(group[item], []).append(position[item])
    return all(max(p) - min(p) + 1 == len(p) for p in members.values())  # each group occupies a block

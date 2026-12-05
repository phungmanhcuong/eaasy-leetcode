def check(args, expected, actual):
    """The input with some disjoint zero-sum runs removed, and no zero-sum run left."""
    original = args[0]
    if not isinstance(actual, list):
        return False
    # no consecutive run of the result may sum to zero
    for i in range(len(actual)):
        total = 0
        for j in range(i, len(actual)):
            total += actual[j]
            if total == 0:
                return False
    # the result must be the original with zero-sum intervals cut out
    n, m = len(original), len(actual)
    prefix = [0]
    for x in original:
        prefix.append(prefix[-1] + x)
    reachable = {(0, 0)}  # (consumed from the original, matched in the result)
    stack = [(0, 0)]
    while stack:
        i, j = stack.pop()
        if i == n and j == m:
            return True
        steps = []
        if i < n and j < m and original[i] == actual[j]:
            steps.append((i + 1, j + 1))
        steps.extend((k, j) for k in range(i + 1, n + 1) if prefix[k] == prefix[i])  # drop original[i:k]
        for state in steps:
            if state not in reachable:
                reachable.add(state)
                stack.append(state)
    return False

def check(args, expected, actual):
    """Any longest list of words, in order, where neighbouring words have different groups."""
    words, groups = args
    if not isinstance(actual, list) or len(actual) != len(expected):
        return False
    where = {w: i for i, w in enumerate(words)}  # words are all different
    if any(w not in where for w in actual):
        return False
    idx = [where[w] for w in actual]
    if any(a >= b for a, b in zip(idx, idx[1:])):
        return False
    return all(groups[a] != groups[b] for a, b in zip(idx, idx[1:]))

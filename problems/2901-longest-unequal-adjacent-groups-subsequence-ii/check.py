def check(args, expected, actual):
    """Any longest list of words, in order, where neighbours differ in group, have equal length, and differ in 1 letter."""
    words, groups = args
    if not isinstance(actual, list) or len(actual) != len(expected):
        return False
    where = {w: i for i, w in enumerate(words)}  # words are all different
    if any(w not in where for w in actual):
        return False
    idx = [where[w] for w in actual]
    for a, b in zip(idx, idx[1:]):
        if a >= b or groups[a] == groups[b] or len(words[a]) != len(words[b]):
            return False
        if sum(x != y for x, y in zip(words[a], words[b])) != 1:
            return False
    return True

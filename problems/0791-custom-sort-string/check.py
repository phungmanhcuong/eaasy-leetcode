from collections import Counter


def check(args, expected, actual):
    """Any permutation of s in which the letters that appear in `order` follow that order."""
    order, s = args
    if not isinstance(actual, str) or Counter(actual) != Counter(s):
        return False
    rank = {c: i for i, c in enumerate(order)}
    ranks = [rank[c] for c in actual if c in rank]
    return ranks == sorted(ranks)

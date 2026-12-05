from collections import Counter
from itertools import groupby


def check(args, expected, actual):
    """Ties may come in any order: same characters, equal characters together, frequencies never increasing."""
    if Counter(actual) != Counter(args[0]):
        return False
    runs = [(c, len(list(g))) for c, g in groupby(actual)]
    if len(runs) != len(set(c for c, _ in runs)):
        return False  # some character appears in two separate groups
    lengths = [n for _, n in runs]
    return lengths == sorted(lengths, reverse=True)

from collections import Counter


def check(args, expected, actual):
    """Any rearrangement of the barcodes in which no two neighbours are equal."""
    codes = args[0]
    if not isinstance(actual, list) or Counter(actual) != Counter(codes):
        return False
    return all(a != b for a, b in zip(actual, actual[1:]))

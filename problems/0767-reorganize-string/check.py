from collections import Counter


def check(args, expected, actual):
    """Any rearrangement of the letters without equal neighbours; "" exactly when none exists."""
    s = args[0]
    possible = max(Counter(s).values()) <= (len(s) + 1) // 2
    if not possible:
        return actual == ""
    return (isinstance(actual, str) and Counter(actual) == Counter(s)
            and all(a != b for a, b in zip(actual, actual[1:])))

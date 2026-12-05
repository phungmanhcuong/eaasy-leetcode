from collections import Counter


def check(args, expected, actual):
    """Any rearrangement of nums in which the parity of every value equals the parity of its index."""
    nums = args[0]
    if not isinstance(actual, list) or Counter(actual) != Counter(nums):
        return False
    return all(x % 2 == i % 2 for i, x in enumerate(actual))

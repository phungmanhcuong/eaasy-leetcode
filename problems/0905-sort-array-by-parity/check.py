from collections import Counter


def check(args, expected, actual):
    """Any rearrangement of nums in which no odd value comes before an even value."""
    nums = args[0]
    if not isinstance(actual, list) or Counter(actual) != Counter(nums):
        return False
    parities = [x % 2 for x in actual]
    return parities == sorted(parities)

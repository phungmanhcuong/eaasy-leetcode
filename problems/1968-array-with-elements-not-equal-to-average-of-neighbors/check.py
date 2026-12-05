def check(args, expected, actual):
    """A rearrangement where no middle number equals the average of its two neighbours."""
    nums = args[0]
    if not isinstance(actual, list) or sorted(actual) != sorted(nums):
        return False
    return all(2 * actual[i] != actual[i - 1] + actual[i + 1] for i in range(1, len(actual) - 1))

def check(args, expected, actual):
    """Any subsequence of length k with the largest possible sum."""
    nums, k = args
    if not isinstance(actual, list) or len(actual) != k or sum(actual) != sum(expected):
        return False
    it = iter(nums)
    return all(any(x == y for y in it) for x in actual)  # appears in nums in this order

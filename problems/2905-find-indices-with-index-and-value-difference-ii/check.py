def check(args, expected, actual):
    """[-1, -1] exactly when no pair works; otherwise any pair that works."""
    nums, index_diff, value_diff = args
    if expected == [-1, -1]:
        return actual == [-1, -1]
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    i, j = actual
    n = len(nums)
    return 0 <= i < n and 0 <= j < n and abs(i - j) >= index_diff and abs(nums[i] - nums[j]) >= value_diff

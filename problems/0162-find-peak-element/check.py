def check(args, expected, actual):
    """Any peak index is accepted: strictly greater than both neighbours (outside the array counts as -infinity)."""
    nums = args[0]
    if not isinstance(actual, int) or isinstance(actual, bool) or not 0 <= actual < len(nums):
        return False
    left_ok = actual == 0 or nums[actual] > nums[actual - 1]
    right_ok = actual == len(nums) - 1 or nums[actual] > nums[actual + 1]
    return left_ok and right_ok

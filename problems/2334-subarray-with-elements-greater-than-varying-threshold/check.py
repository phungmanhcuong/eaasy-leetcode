def check(args, expected, actual):
    """-1 exactly when no size works; otherwise any size k with a window whose numbers are all > threshold / k."""
    nums, threshold = args
    if expected == -1:
        return actual == -1
    k = actual
    if not isinstance(k, int) or not 1 <= k <= len(nums):
        return False
    return any(all(x * k > threshold for x in nums[i : i + k]) for i in range(len(nums) - k + 1))

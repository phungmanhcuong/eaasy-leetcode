def check(args, expected, actual):
    """-1 exactly when impossible; otherwise any number that is neither the smallest nor the largest."""
    nums = args[0]
    if expected == -1:
        return actual == -1
    return actual in nums and actual != min(nums) and actual != max(nums)

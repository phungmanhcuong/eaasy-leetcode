def check(args, expected, actual):
    nums, target = args
    if expected == [-1, -1]:
        return actual == [-1, -1]
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    i, j = actual
    n = len(nums)
    if not (0 <= i < n and 0 <= j < n) or i == j:
        return False
    if nums[i] + nums[j] != target or nums[i] <= nums[j]:
        return False
    return nums[i] * nums[j] == nums[expected[0]] * nums[expected[1]]  # any pair with the best product is fine

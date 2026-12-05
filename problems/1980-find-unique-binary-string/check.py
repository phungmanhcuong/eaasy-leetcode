def check(args, expected, actual):
    """Any binary string of the same length that is not in the list."""
    nums = args[0]
    return (isinstance(actual, str) and len(actual) == len(nums[0])
            and set(actual) <= {"0", "1"} and actual not in nums)

def check(args, expected, actual):
    """Any arr for which some k > 0 turns it into exactly the given numbers (arr - k and arr + k)."""
    nums = args[0]
    if not isinstance(actual, list) or len(actual) * 2 != len(nums):
        return False
    target = sorted(nums)
    for k in {abs(a - b) for a in nums for b in nums}:
        if k > 0 and k % 2 == 0:
            k //= 2
            if sorted([x - k for x in actual] + [x + k for x in actual]) == target:
                return True
    return False

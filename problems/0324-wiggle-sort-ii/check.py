def check(args, expected, actual):
    """Any arrangement is right if it uses the same numbers and satisfies a[0] < a[1] > a[2] < a[3] ..."""
    if sorted(actual) != sorted(args[0]):
        return False
    for i in range(1, len(actual)):
        if i % 2 == 1 and not actual[i - 1] < actual[i]:
            return False
        if i % 2 == 0 and not actual[i - 1] > actual[i]:
            return False
    return True

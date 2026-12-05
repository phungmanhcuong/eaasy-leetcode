def check(args, expected, actual):
    """[-1, -1] when no split exists; otherwise any [i, j] whose three parts have equal binary values."""
    arr = args[0]
    if expected == [-1, -1]:
        return actual == [-1, -1]
    if not isinstance(actual, list) or len(actual) != 2:
        return False
    i, j = actual
    if not (0 <= i and i + 1 < j < len(arr)):
        return False

    def value(bits):
        return int("".join(map(str, bits)), 2)

    return value(arr[: i + 1]) == value(arr[i + 1 : j]) == value(arr[j:])

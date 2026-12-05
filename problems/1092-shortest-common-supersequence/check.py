def check(args, expected, actual):
    """Any string of the same length as the sample answer that has both inputs as subsequences."""
    str1, str2 = args
    if not isinstance(actual, str) or len(actual) != len(expected):
        return False

    def is_subsequence(small, big):
        it = iter(big)
        return all(c in it for c in small)

    return is_subsequence(str1, actual) and is_subsequence(str2, actual)

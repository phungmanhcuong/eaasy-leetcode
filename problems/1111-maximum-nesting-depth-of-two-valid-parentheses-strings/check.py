def check(args, expected, actual):
    """A 0/1 label per bracket; both groups are valid strings and the larger depth is as small as possible."""
    seq = args[0]
    if not isinstance(actual, list) or len(actual) != len(seq) or any(x not in (0, 1) for x in actual):
        return False

    def depth(s):
        """Maximum nesting depth, or -1 if the string is not valid."""
        best = cur = 0
        for c in s:
            cur += 1 if c == "(" else -1
            if cur < 0:
                return -1
            best = max(best, cur)
        return best if cur == 0 else -1

    a = depth([c for c, g in zip(seq, actual) if g == 0])
    b = depth([c for c, g in zip(seq, actual) if g == 1])
    if a < 0 or b < 0:
        return False
    return max(a, b) == (depth(seq) + 1) // 2  # the optimum is half of the original depth, rounded up

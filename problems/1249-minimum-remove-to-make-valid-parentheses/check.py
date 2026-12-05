def check(args, expected, actual):
    """A valid string obtained by deleting as few brackets as the sample answer deletes."""
    s = args[0]
    if not isinstance(actual, str) or len(actual) != len(expected):
        return False
    balance = 0
    for c in actual:
        balance += (c == "(") - (c == ")")
        if balance < 0:
            return False
    if balance != 0:
        return False
    it = iter(s)
    if not all(c in it for c in actual):
        return False  # must be a subsequence of s
    letters = [c for c in s if c not in "()"]
    return [c for c in actual if c not in "()"] == letters  # only brackets may be removed

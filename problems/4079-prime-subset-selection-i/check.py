def check(args, expected, actual):
    n, s = args
    if not isinstance(actual, list) or len(actual) != len(expected):
        return False
    if actual != sorted(actual) or len(set(actual)) != len(actual):
        return False
    def prime(p):
        return p >= 2 and all(p % d for d in range(2, int(p ** 0.5) + 1))
    return all(prime(p) and p <= n for p in actual) and sum(actual) <= s

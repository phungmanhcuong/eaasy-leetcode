def check(args, expected, actual):
    """Any split of exactly numArrows arrows that gives Bob the best possible score."""
    num, alice = args

    def score(bob):
        return sum(k for k in range(12) if bob[k] > alice[k])

    return (isinstance(actual, list) and len(actual) == 12 and all(x >= 0 for x in actual)
            and sum(actual) == num and score(actual) == score(expected))

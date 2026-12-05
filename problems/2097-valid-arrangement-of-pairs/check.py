def check(args, expected, actual):
    """Any order that uses every pair exactly once and where each pair starts where the last one ended."""
    pairs = args[0]
    if not isinstance(actual, list) or len(actual) != len(pairs):
        return False
    if sorted(map(tuple, actual)) != sorted(map(tuple, pairs)):
        return False
    return all(actual[i][1] == actual[i + 1][0] for i in range(len(actual) - 1))

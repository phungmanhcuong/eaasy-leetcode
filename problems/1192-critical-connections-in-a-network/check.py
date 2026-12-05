def check(args, expected, actual):
    """The same set of undirected edges as the expected bridges, in any order and orientation."""
    if not isinstance(actual, list):
        return False
    try:
        got = [frozenset(edge) for edge in actual]
    except TypeError:
        return False
    if any(len(edge) != 2 for edge in got) or len(set(got)) != len(got):
        return False
    return set(got) == {frozenset(edge) for edge in expected}

def check(args, expected, actual):
    """Any valid order is accepted; when no order exists the answer must be an empty list."""
    n, prerequisites = args
    possible = expected != [] or n == 0
    if not possible:
        return actual == []
    if sorted(actual) != list(range(n)):
        return False
    position = {course: i for i, course in enumerate(actual)}
    return all(position[b] < position[a] for a, b in prerequisites)

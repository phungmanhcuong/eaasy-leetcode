def check(args, expected, actual):
    """Any team of the same size as the sample answer whose members cover every required skill."""
    skills, people = args
    if not isinstance(actual, list) or len(actual) != len(expected) or len(set(actual)) != len(actual):
        return False
    if any(not isinstance(i, int) or not 0 <= i < len(people) for i in actual):
        return False
    covered = set()
    for i in actual:
        covered.update(people[i])
    return set(skills) <= covered

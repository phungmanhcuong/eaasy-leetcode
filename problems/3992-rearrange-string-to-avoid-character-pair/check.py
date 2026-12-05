def check(args, expected, actual):
    s, x, y = args
    if not isinstance(actual, str) or sorted(actual) != sorted(s):
        return False
    last_y = actual.rfind(y)
    first_x = actual.find(x)
    return last_y == -1 or first_x == -1 or last_y < first_x

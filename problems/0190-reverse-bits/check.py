def check(args, expected, actual):
    """Java returns a signed 32-bit int, Python an unsigned value: compare the 32 bits."""
    return isinstance(actual, int) and (actual & 0xFFFFFFFF) == (expected & 0xFFFFFFFF)

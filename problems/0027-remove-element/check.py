def check(args, expected, actual):
    """The first k items may be in any order: compare k and the sorted items."""
    return actual["k"] == expected["k"] and sorted(actual["items"]) == sorted(expected["items"])

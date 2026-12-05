def check(args, expected, actual):
    """A height-balanced BST holding exactly the same values as the input tree."""
    def values(level):
        return sorted(v for v in level if v is not None)

    if not isinstance(actual, list) or values(actual) != values(args[0]):
        return False
    # rebuild the tree from the level-order list
    nodes = [None if v is None else [v, None, None] for v in actual]
    if not nodes:
        return False
    kids = iter(nodes[1:])
    for node in nodes:
        if node is not None:
            node[1] = next(kids, None)
            node[2] = next(kids, None)

    def walk(node, low, high):
        """(is a valid BST within the bounds and balanced, height)"""
        if node is None:
            return True, 0
        if not (low < node[0] < high):
            return False, 0
        ok_left, h_left = walk(node[1], low, node[0])
        ok_right, h_right = walk(node[2], node[0], high)
        return ok_left and ok_right and abs(h_left - h_right) <= 1, 1 + max(h_left, h_right)

    return walk(nodes[0], float("-inf"), float("inf"))[0]

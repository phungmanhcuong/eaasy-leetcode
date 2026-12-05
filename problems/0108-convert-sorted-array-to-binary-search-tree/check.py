def check(args, expected, actual):
    """Any height-balanced search tree with exactly the given values is accepted.

    `actual` is the tree in level order with nulls, as LeetCode prints it.
    """
    nums = args[0]
    if not actual:
        return not nums
    # rebuild the tree from the level-order list
    nodes = [None if v is None else {"val": v, "left": None, "right": None} for v in actual]
    kids = iter(nodes[1:])
    for node in nodes:
        if node is not None:
            node["left"] = next(kids, None)
            node["right"] = next(kids, None)
    inorder = []

    def height(node):
        """Returns the height, or -1 when the subtree is not balanced."""
        if node is None:
            return 0
        lh = height(node["left"])
        inorder.append(node["val"])
        rh = height(node["right"])
        if lh < 0 or rh < 0 or abs(lh - rh) > 1:
            return -1
        return 1 + max(lh, rh)

    return height(nodes[0]) >= 0 and inorder == nums

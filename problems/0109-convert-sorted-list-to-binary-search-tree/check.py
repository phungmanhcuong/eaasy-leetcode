def check(args, expected, actual):
    """Any height-balanced search tree with exactly the list's values is accepted (level order with nulls)."""
    nums = args[0]
    if not actual:
        return not nums
    nodes = [None if v is None else {"val": v, "left": None, "right": None} for v in actual]
    kids = iter(nodes[1:])
    for node in nodes:
        if node is not None:
            node["left"] = next(kids, None)
            node["right"] = next(kids, None)
    inorder = []

    def height(node):
        if node is None:
            return 0
        lh = height(node["left"])
        inorder.append(node["val"])
        rh = height(node["right"])
        if lh < 0 or rh < 0 or abs(lh - rh) > 1:
            return -1
        return 1 + max(lh, rh)

    return height(nodes[0]) >= 0 and inorder == nums

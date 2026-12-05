def nested(node):
    """A leaf is 0 or 1, an inner node is [topLeft, topRight, bottomLeft, bottomRight]."""
    if node is None:
        return "null node"
    if node.isLeaf:
        return 1 if node.val else 0
    return [nested(node.topLeft), nested(node.topRight), nested(node.bottomLeft), nested(node.bottomRight)]


def run(args):
    """args: [grid]. Returns the tree in nested form; a tree that is not fully merged differs from the answer."""
    return nested(Solution().construct(args[0]))

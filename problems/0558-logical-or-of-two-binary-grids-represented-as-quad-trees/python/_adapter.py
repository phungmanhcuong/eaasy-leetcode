def build(o):
    """A leaf is 0 or 1, an inner node is [topLeft, topRight, bottomLeft, bottomRight]."""
    if isinstance(o, list):
        return Node(False, False, *[build(x) for x in o])
    return Node(o == 1, True)


def nested(node):
    if node is None:
        return "null node"
    if node.isLeaf:
        return 1 if node.val else 0
    return [nested(node.topLeft), nested(node.topRight), nested(node.bottomLeft), nested(node.bottomRight)]


def run(args):
    """args: [tree 1, tree 2] in nested form. Returns the result in the same form."""
    return nested(Solution().intersect(build(args[0]), build(args[1])))

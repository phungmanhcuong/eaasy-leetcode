def build(vals):
    """Builds an N-ary tree from LeetCode's level-order form: the children of each node end with None."""
    if not vals or vals[0] is None:
        return None
    root = Node(vals[0])
    queue = deque([root])
    i = 2  # vals[1] is the None that closes the root's own group
    while queue and i < len(vals):
        parent = queue.popleft()
        while i < len(vals) and vals[i] is not None:
            child = Node(vals[i])
            parent.children.append(child)
            queue.append(child)
            i += 1
        i += 1  # the None that ends this parent's children
    return root


def run(args):
    """args: [N-ary tree in level-order form]."""
    return Solution().levelOrder(build(args[0]))

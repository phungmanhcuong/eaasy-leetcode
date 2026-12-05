def run(args):
    """args: [level-order values with nulls]. Builds the tree, calls connect, and returns one list per level,
    read by following the next pointers from the leftmost node of that level."""
    vals = args[0]
    root = None
    if vals and vals[0] is not None:
        root = Node(vals[0])
        queue = deque([root])
        i = 1
        while queue and i < len(vals):
            node = queue.popleft()
            if vals[i] is not None:
                node.left = Node(vals[i])
                queue.append(node.left)
            i += 1
            if i < len(vals) and vals[i] is not None:
                node.right = Node(vals[i])
                queue.append(node.right)
            i += 1
    res = Solution().connect(root)
    levels = []
    start = res
    while start:
        level = []
        next_start = None
        node = start
        while node:
            level.append(node.val)
            if next_start is None:
                next_start = node.left or node.right
            node = node.next
        levels.append(level)
        start = next_start
    return levels

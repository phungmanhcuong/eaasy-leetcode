def run(args):
    """args: [tree in level order]. Serialises with one Codec, deserialises with another, returns level order."""
    vals = args[0]
    root = None
    if vals and vals[0] is not None:
        root = TreeNode(vals[0])
        queue = deque([root])
        i = 1
        while queue and i < len(vals):
            node = queue.popleft()
            if vals[i] is not None:
                node.left = TreeNode(vals[i])
                queue.append(node.left)
            i += 1
            if i < len(vals) and vals[i] is not None:
                node.right = TreeNode(vals[i])
                queue.append(node.right)
            i += 1
    data = Codec().serialize(root)
    if not isinstance(data, str):
        return "serialize must return a string"
    copy = Codec().deserialize(data)
    if root is not None and copy is root:
        return "deserialize returned the original object"
    out = []
    queue = deque([copy])
    while queue:
        node = queue.popleft()
        if node is None:
            out.append(None)
        else:
            out.append(node.val)
            queue.append(node.left)
            queue.append(node.right)
    while out and out[-1] is None:
        out.pop()  # LeetCode's level-order form has no trailing nulls
    return out

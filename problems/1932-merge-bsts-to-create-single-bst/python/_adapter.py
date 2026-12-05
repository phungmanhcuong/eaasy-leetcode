def run(args):
    """args: [list of small trees in level order]. Returns the merged tree in level order, or None."""

    def build(vals):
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
        return root

    root = Solution().canMerge([build(t) for t in args[0]])
    if root is None:
        return None
    out, level = [], [root]
    while level:  # level order with nulls for missing children
        nxt = []
        for node in level:
            if node is None:
                out.append(None)
            else:
                out.append(node.val)
                nxt += [node.left, node.right]
        level = nxt if any(nxt) else []
    while out and out[-1] is None:
        out.pop()  # no trailing nulls
    return out

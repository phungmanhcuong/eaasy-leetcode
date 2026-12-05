def run(args):
    """args: [tree in level order (distinct values), value of the target node, k]."""
    vals, target_val, k = args
    by_val = {}
    root = None
    if vals and vals[0] is not None:
        root = TreeNode(vals[0])
        by_val[root.val] = root
        queue = deque([root])
        i = 1
        while queue and i < len(vals):
            node = queue.popleft()
            if vals[i] is not None:
                node.left = TreeNode(vals[i])
                by_val[vals[i]] = node.left
                queue.append(node.left)
            i += 1
            if i < len(vals) and vals[i] is not None:
                node.right = TreeNode(vals[i])
                by_val[vals[i]] = node.right
                queue.append(node.right)
            i += 1
    return Solution().distanceK(root, by_val[target_val], k)

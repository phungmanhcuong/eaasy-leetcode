def run(args):
    """args: [tree in level order, value of p, value of q]. Returns the value of the node the solution returns."""
    vals, p_val, q_val = args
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
    res = Solution().lowestCommonAncestor(root, by_val[p_val], by_val[q_val])
    return res.val if res else None

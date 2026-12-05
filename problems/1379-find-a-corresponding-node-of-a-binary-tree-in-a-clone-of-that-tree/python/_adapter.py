def run(args):
    """args: [tree in level order, value of the target node]. Checks that the answer is a node of the clone."""
    vals, target_val = args

    def build(by_val):
        if not vals or vals[0] is None:
            return None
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
        return root

    original_by_val, cloned_by_val = {}, {}
    original, cloned = build(original_by_val), build(cloned_by_val)
    res = Solution().getTargetCopy(original, cloned, original_by_val[target_val])
    if res is None:
        return None
    if cloned_by_val.get(res.val) is not res:
        return "returned a node that is not from the cloned tree"
    return res.val

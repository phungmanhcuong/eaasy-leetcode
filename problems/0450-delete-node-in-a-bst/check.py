def check(args, expected, actual):
    """Any valid result is right: a binary search tree that holds exactly the original keys without the deleted one."""
    def build(vals):
        if not vals or vals[0] is None:
            return None
        root = [vals[0], None, None]
        queue = [root]
        i = 1
        while queue and i < len(vals):
            node = queue.pop(0)
            for side in (1, 2):
                if i < len(vals) and vals[i] is not None:
                    node[side] = [vals[i], None, None]
                    queue.append(node[side])
                i += 1
        return root

    def inorder(node, out):
        if node:
            inorder(node[1], out)
            out.append(node[0])
            inorder(node[2], out)
        return out

    keys = inorder(build(actual or []), [])
    want = sorted(v for v in args[0] if v is not None and v != args[1])
    # an inorder walk of a BST is sorted; a sorted inorder walk with distinct keys means the tree is a BST
    return keys == want

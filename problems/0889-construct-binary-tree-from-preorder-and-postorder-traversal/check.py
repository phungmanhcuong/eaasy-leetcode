from collections import deque


def _traversals(vals):
    """Preorder and postorder of the tree given in LeetCode's level-order form."""
    if not vals or vals[0] is None:
        return [], []
    left, right = {}, {}
    queue = deque([0])
    nodes = {0: vals[0]}
    i, next_id = 1, 1
    while queue and i < len(vals):
        parent = queue.popleft()
        for side in (left, right):
            if i < len(vals):
                if vals[i] is not None:
                    nodes[next_id] = vals[i]
                    side[parent] = next_id
                    queue.append(next_id)
                    next_id += 1
                i += 1
    pre, post = [], []
    stack = [(0, False)]
    while stack:
        node, done = stack.pop()
        if done:
            post.append(nodes[node])
            continue
        pre.append(nodes[node])
        stack.append((node, True))
        if node in right:
            stack.append((right[node], False))
        if node in left:
            stack.append((left[node], False))
    return pre, post


def check(args, expected, actual):
    """Any binary tree whose preorder and postorder traversals are the given ones."""
    preorder, postorder = args
    if not isinstance(actual, list):
        return False
    pre, post = _traversals(actual)
    return pre == preorder and post == postorder

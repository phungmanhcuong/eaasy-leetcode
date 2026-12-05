def run(args):
    """args: [[[val, random_index or None], ...]]. Builds the list, copies it, returns the copy in the same form.

    Returns an error text when the copy shares a node with the original or the original was changed.
    """
    spec = args[0]
    nodes = [Node(val) for val, _ in spec]
    for i, (_, r) in enumerate(spec):
        nodes[i].next = nodes[i + 1] if i + 1 < len(nodes) else None
        nodes[i].random = nodes[r] if r is not None else None
    copy_head = Solution().copyRandomList(nodes[0] if nodes else None)
    for i, (_, r) in enumerate(spec):  # the original must be intact
        want_next = nodes[i + 1] if i + 1 < len(nodes) else None
        want_random = nodes[r] if r is not None else None
        if nodes[i].next is not want_next or nodes[i].random is not want_random:
            return "the original list was changed"
    original_ids = {id(n) for n in nodes}
    copies = []
    node = copy_head
    while node:
        if id(node) in original_ids:
            return "the copy contains a node of the original list"
        copies.append(node)
        node = node.next
    index = {id(n): i for i, n in enumerate(copies)}
    out = []
    for n in copies:
        if n.random is not None and id(n.random) not in index:
            return "a random pointer of the copy leaves the copy"
        out.append([n.val, index[id(n.random)] if n.random is not None else None])
    return out

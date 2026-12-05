def run(args):
    """args: [values, pos]. Returns the index of the node the solution returns, or -1 for None."""
    values, pos = args
    nodes = [ListNode(v) for v in values]
    for a, b in zip(nodes, nodes[1:]):
        a.next = b
    if nodes and pos >= 0:
        nodes[-1].next = nodes[pos]
    res = Solution().detectCycle(nodes[0] if nodes else None)
    for i, node in enumerate(nodes):
        if node is res:
            return i
    return -1 if res is None else -2  # -2: a node that is not part of the list

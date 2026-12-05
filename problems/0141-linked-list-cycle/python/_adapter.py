def run(args):
    """args: [values, pos]. Builds the list, links the tail to the node at index pos (-1: no cycle)."""
    values, pos = args
    nodes = [ListNode(v) for v in values]
    for a, b in zip(nodes, nodes[1:]):
        a.next = b
    if nodes and pos >= 0:
        nodes[-1].next = nodes[pos]
    return Solution().hasCycle(nodes[0] if nodes else None)

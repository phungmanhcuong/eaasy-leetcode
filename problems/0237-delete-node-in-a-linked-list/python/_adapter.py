def run(args):
    """args: [list values, value of the node to delete]. Calls deleteNode on that node; returns the list."""
    vals, target = args
    nodes = [ListNode(v) for v in vals]
    for a, b in zip(nodes, nodes[1:]):
        a.next = b
    node = next(n for n in nodes if n.val == target)
    Solution().deleteNode(node)
    out = []
    n = nodes[0]
    while n:
        out.append(n.val)
        n = n.next
    return out

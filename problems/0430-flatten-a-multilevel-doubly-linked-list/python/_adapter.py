def build(items):
    """An element is a value, or [value, child list] for a node that has a child."""
    head = tail = None
    for item in items:
        if isinstance(item, list):
            node = Node(item[0])
            node.child = build(item[1])
        else:
            node = Node(item)
        if head is None:
            head = node
        else:
            tail.next = node
            node.prev = tail
        tail = node
    return head


def run(args):
    """args: [list]. Returns the flattened values, or an error text if a child or prev pointer is wrong."""
    res = Solution().flatten(build(args[0]))
    out = []
    prev = None
    node = res
    while node:
        if node.child is not None:
            return f"node {node.val} still has a child"
        if node.prev is not prev:
            return f"wrong prev pointer at node {node.val}"
        out.append(node.val)
        prev, node = node, node.next
        if len(out) > 100000:
            return "the list does not end"
    return out

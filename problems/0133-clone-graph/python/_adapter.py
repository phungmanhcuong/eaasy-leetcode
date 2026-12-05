def run(args):
    """args: [adjacency list]: entry i lists the neighbours of the node with value i + 1.

    Clones the graph from node 1 and returns the clone's adjacency list in the same form,
    or an error text when the clone shares a node with the original.
    """
    adj = args[0]
    n = len(adj)
    nodes = [None] + [Node(i) for i in range(1, n + 1)]
    for i in range(1, n + 1):
        nodes[i].neighbors = [nodes[v] for v in adj[i - 1]]
    clone = Solution().cloneGraph(nodes[1] if n else None)
    if clone is None:
        return []
    original_ids = {id(x) for x in nodes[1:]}
    by_val = {clone.val: clone}
    queue = deque([clone])
    while queue:
        node = queue.popleft()
        if id(node) in original_ids:
            return "the clone contains a node of the original graph"
        for nb in node.neighbors:
            known = by_val.get(nb.val)
            if known is None:
                by_val[nb.val] = nb
                queue.append(nb)
            elif known is not nb:
                return f"two different clone nodes carry the value {nb.val}"
    return [[nb.val for nb in by_val[v].neighbors] for v in sorted(by_val)]

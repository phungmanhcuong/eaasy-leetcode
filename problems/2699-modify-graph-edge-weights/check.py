def check(args, expected, actual):
    """[] exactly when impossible; otherwise the same edges, known weights kept, unknown weights in [1, 2e9],
    and the shortest path from source to destination equal to target."""
    import heapq

    n, edges, source, destination, target = args
    if expected == []:
        return actual == []
    if not isinstance(actual, list) or len(actual) != len(edges):
        return False
    adj = [[] for _ in range(n)]
    for (a, b, w), out in zip(edges, actual):
        if list(out[:2]) != [a, b]:
            return False
        if w != -1 and out[2] != w:
            return False
        if w == -1 and not 1 <= out[2] <= 2 * 10**9:
            return False
        adj[a].append((b, out[2]))
        adj[b].append((a, out[2]))
    dist = [float("inf")] * n
    dist[source] = 0
    heap = [(0, source)]
    while heap:
        d, v = heapq.heappop(heap)
        if d > dist[v]:
            continue
        for u, w in adj[v]:
            if d + w < dist[u]:
                dist[u] = d + w
                heapq.heappush(heap, (dist[u], u))
    return dist[destination] == target

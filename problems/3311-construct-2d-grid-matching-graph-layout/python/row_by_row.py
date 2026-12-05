class Solution:
    def constructGridLayout(self, n: int, edges: List[List[int]]) -> List[List[int]]:
        adj = defaultdict(list)
        for a, b in edges:
            adj[a].append(b)
            adj[b].append(a)
        corner = min(range(n), key=lambda v: len(adj[v]))  # corners have the fewest neighbours
        corner_degree = len(adj[corner])
        used = {corner}
        first = [corner]
        cur = corner
        while True:  # walk along the edge of the grid to the next corner
            options = [u for u in adj[cur] if u not in used]
            if not options:
                break  # the path ended (a single row)
            nxt = min(options, key=lambda u: len(adj[u]))  # the edge of the grid has the fewest neighbours
            first.append(nxt)
            used.add(nxt)
            cur = nxt
            if corner_degree > 1 and len(adj[nxt]) == corner_degree:
                break  # reached the other corner of this row
        grid = [first]
        while len(used) < n:
            row = []
            for v in grid[-1]:
                below = next(u for u in adj[v] if u not in used)  # the only unused neighbour
                row.append(below)
                used.add(below)
            grid.append(row)
        return grid

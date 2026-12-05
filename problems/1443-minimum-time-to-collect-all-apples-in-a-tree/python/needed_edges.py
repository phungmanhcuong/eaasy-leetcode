class Solution:
    def minTime(self, n: int, edges: List[List[int]], hasApple: List[bool]) -> int:
        adj = defaultdict(list)
        for a, b in edges:  # edges have no fixed direction
            adj[a].append(b)
            adj[b].append(a)
        parent = {0: None}
        order, stack = [], [0]
        while stack:  # parents before children
            v = stack.pop()
            order.append(v)
            for u in adj[v]:
                if u not in parent:
                    parent[u] = v
                    stack.append(u)
        needed = list(hasApple)  # needed[v]: the subtree of v holds an apple
        time = 0
        for v in reversed(order[1:]):  # children before parents; skip the root
            if needed[v]:
                time += 2  # walk down to v and back up
                needed[parent[v]] = True
        return time

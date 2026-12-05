class Solution:
    def sortItems(self, n: int, m: int, group: List[int], beforeItems: List[List[int]]) -> List[int]:
        g = group[:]
        groups = m
        for i in range(n):
            if g[i] == -1:
                g[i] = groups  # an ungrouped item forms a group of its own
                groups += 1

        def topological_order(count: int, edges: List[Tuple[int, int]]) -> Optional[List[int]]:
            """Kahn's algorithm; None if the graph has a cycle."""
            nxt = [[] for _ in range(count)]
            indegree = [0] * count
            for a, b in edges:
                nxt[a].append(b)
                indegree[b] += 1
            queue = deque(i for i in range(count) if indegree[i] == 0)
            order = []
            while queue:
                u = queue.popleft()
                order.append(u)
                for v in nxt[u]:
                    indegree[v] -= 1
                    if indegree[v] == 0:
                        queue.append(v)
            return order if len(order) == count else None

        item_edges = [(b, i) for i in range(n) for b in beforeItems[i]]
        # a dependency between different groups orders the groups
        group_edges = [(g[b], g[i]) for b, i in item_edges if g[b] != g[i]]
        item_order = topological_order(n, item_edges)
        group_order = topological_order(groups, group_edges)
        if item_order is None or group_order is None:
            return []
        members = [[] for _ in range(groups)]
        for item in item_order:
            members[g[item]].append(item)  # inside a group the items keep their topological order
        return [item for grp in group_order for item in members[grp]]

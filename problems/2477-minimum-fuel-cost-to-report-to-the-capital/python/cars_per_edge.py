class Solution:
    def minimumFuelCost(self, roads: List[List[int]], seats: int) -> int:
        n = len(roads) + 1
        adj = defaultdict(list)
        for a, b in roads:
            adj[a].append(b)
            adj[b].append(a)
        parent = [-2] * n
        parent[0] = -1
        order = [0]  # parents before children
        for v in order:
            for u in adj[v]:
                if parent[u] == -2:
                    parent[u] = v
                    order.append(u)
        size = [1] * n  # people in each subtree
        fuel = 0
        for v in reversed(order[1:]):  # children before parents; skip the capital
            fuel += (size[v] + seats - 1) // seats  # cars needed on the road above v
            size[parent[v]] += size[v]
        return fuel
